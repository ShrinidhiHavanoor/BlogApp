package com.blog.app.service;

import com.blog.app.generated.model.Blog;
import com.blog.app.generated.model.BlogRequest;

import java.util.List;

public interface BlogService {
    List<Blog> getAllBlogs();

    Blog createBlog(BlogRequest blogRequest);
}
