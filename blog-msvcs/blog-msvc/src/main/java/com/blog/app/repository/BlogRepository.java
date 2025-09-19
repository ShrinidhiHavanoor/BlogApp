package com.blog.app.repository;

import com.blog.app.entity.BlogEntity;
import com.blog.app.generated.model.Blog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface BlogRepository extends JpaRepository<BlogEntity, Long> , JpaSpecificationExecutor<BlogEntity> {
}
