package com.blog.app.controller;

import com.blog.app.generated.controller.BlogsApi;
import com.blog.app.generated.model.Blog;
import com.blog.app.generated.model.BlogRequest;
import com.blog.app.service.BlogService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@AllArgsConstructor
@RequestMapping("/api/v1")
@CrossOrigin("http://localhost:")
public class BlogController implements BlogsApi {
    private final BlogService blogservice;
    @Override
    public ResponseEntity<List<Blog>> getAllBlogs() {
        log.info("inside GetAllBlogs");
        List<Blog> blogs=blogservice.getAllBlogs();
        return ResponseEntity.ok(blogs);
    }

    @Override
    public ResponseEntity<Blog> createBlog(BlogRequest blogRequest) {
        log.info("inside createBlog");
        Blog blog=blogservice.createBlog(blogRequest);
        return new ResponseEntity<>(blog, HttpStatus.CREATED);
    }
}
