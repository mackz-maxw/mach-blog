package com.myblog.vueblog.controller;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.map.MapUtil;
import cn.hutool.crypto.SecureUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.myblog.vueblog.common.dto.LoginDto;
import com.myblog.vueblog.common.dto.RegisterDto;
import com.myblog.vueblog.common.lang.Result;
import com.myblog.vueblog.entity.User;
import com.myblog.vueblog.service.UserService;
import com.myblog.vueblog.util.JwtUtils;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authz.annotation.RequiresAuthentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import java.time.LocalDateTime;

@Slf4j
@RestController
public class AccountController {

    @Autowired
    UserService userService;

    @Autowired
    JwtUtils jwtUtils;

    @RequestMapping("/login")
    public Result login(@Validated @RequestBody LoginDto loginDto, HttpServletResponse response){
        log.info("Received login request: {}", loginDto);
        User user = userService.getOne(new QueryWrapper<User>().eq("username", loginDto.getUsername()));
        Assert.notNull(user,"User not exist");
        // If password match 
        if(!user.getPassword().equals(SecureUtil.md5(loginDto.getPassword()))){
            return Result.fail("Password not correct");
        }
        String jwt = jwtUtils.generateToken(user.getId());

        // Put token into header
        response.setHeader("Authorization",jwt);
        response.setHeader("Access-control-Expose-Headers","Authorization");

        return Result.succ(MapUtil.builder()
                .put("id",user.getId())
                .put("username",user.getUsername())
                .put("avatar",user.getAvatar())
                .put("email",user.getEmail()).map()

        );
    }

    @PostMapping("/register")
    public Result register(@Validated @RequestBody RegisterDto registerDto) {
        log.info("Received register request: {}", registerDto);

        // Check duplicate username
        User exist = userService.getOne(new QueryWrapper<User>().eq("username", registerDto.getUsername()));
        if (exist != null) {
            return Result.fail("Username already exists");
        }

        // Create user
        User user = new User();
        user.setUsername(registerDto.getUsername());
        user.setEmail(registerDto.getEmail());
        user.setPassword(SecureUtil.md5(registerDto.getPassword()));
        user.setStatus(0);
        user.setCreated(LocalDateTime.now());
        user.setLastLogin(LocalDateTime.now());

        // Optional: default avatar
        if (user.getAvatar() == null) {
            user.setAvatar("https://i.pravatar.cc/150?img=3");
        }

        boolean ok = userService.save(user);
        if (!ok) {
            return Result.fail("Register failed");
        }

        return Result.succ(MapUtil.builder()
                .put("id", user.getId())
                .put("username", user.getUsername())
                .put("avatar", user.getAvatar())
                .put("email", user.getEmail())
                .map());
    }

    //需要认证权限才能退出登录
    @RequiresAuthentication
    @RequestMapping("/logout")
    public Result logout() {
        //退出登录
        SecurityUtils.getSubject().logout();
        return Result.succ("注销成功");
    }



}
