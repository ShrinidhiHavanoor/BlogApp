package com.blog.app.dao;

import com.blog.app.generated.model.Blog;
import com.blog.app.generated.model.BlogRequest;

import java.util.List;

public interface BlogDao {
    List<Blog> getAllBlogs();

    Blog createBlog(BlogRequest blogRequest);
}
