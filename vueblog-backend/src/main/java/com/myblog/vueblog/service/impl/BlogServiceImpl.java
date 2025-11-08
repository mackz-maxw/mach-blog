package com.myblog.vueblog.service.impl;

import com.myblog.vueblog.entity.Blog;
import com.myblog.vueblog.mapper.BlogMapper;
import com.myblog.vueblog.service.BlogService;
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
public class BlogServiceImpl extends ServiceImpl<BlogMapper, Blog> implements BlogService {

}
