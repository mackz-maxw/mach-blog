package com.myblog.vueblog.service.impl;

import com.myblog.vueblog.entity.User;
import com.myblog.vueblog.mapper.UserMapper;
import com.myblog.vueblog.service.UserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author anonymous
 * @since 2025-04-17
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

}
