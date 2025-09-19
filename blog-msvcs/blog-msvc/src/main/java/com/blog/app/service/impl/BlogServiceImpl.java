package com.blog.app.service.impl;

import com.blog.app.dao.BlogDao;
import com.blog.app.generated.model.Blog;
import com.blog.app.generated.model.BlogRequest;
import com.blog.app.service.BlogService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@AllArgsConstructor
public class BlogServiceImpl implements BlogService {
    private final BlogDao blogDao;
    @Override
    public List<Blog> getAllBlogs() {
        return blogDao.getAllBlogs();
    }

    @Override
    public Blog createBlog(BlogRequest blogRequest) {
        return blogDao.createBlog(blogRequest);
    }
}
