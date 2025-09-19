package com.blog.app.dao.impl;

import com.blog.app.dao.BlogDao;
import com.blog.app.entity.BlogEntity;
import com.blog.app.generated.model.Blog;
import com.blog.app.generated.model.BlogRequest;
import com.blog.app.repository.BlogRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
@AllArgsConstructor
public class BlogDaoImpl implements BlogDao {
    private final BlogRepository blogRepository;
    @Override
    public List<Blog> getAllBlogs() {
        List<BlogEntity> blogEntityList=blogRepository.findAll();
        List<Blog> blogs=new ArrayList<>();
        for(BlogEntity blogEntity:blogEntityList){
            Blog blog = new Blog();
            BeanUtils.copyProperties(blogEntity, blog);
            blogs.add(blog);
        }
//        blogs = blogEntityList.stream().map( blogEntity -> {
//            Blog blog = new Blog();
//            BeanUtils.copyProperties(blogEntity, blog);
//            return blog;
//        }).toList();
        return  blogs;
    }

    @Override
    public Blog createBlog(BlogRequest blogRequest) {
        BlogEntity newEntity=new BlogEntity();
        newEntity.setTitle(blogRequest.getTitle());
        newEntity.setDescription(blogRequest.getDescription());
        BlogEntity blogEntity= blogRepository.save(newEntity);
        Blog blog=new Blog();
        BeanUtils.copyProperties(blogEntity,blog);
        return blog;
    }
}
