package com.blog.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.entity.Blog;

public interface BlogService extends IService<Blog> {

    Page<Blog> getBlogPage(Integer pageNum, Integer pageSize, Long userId);

    Blog getBlogDetail(Long id);

    boolean publishBlog(Blog blog);

    boolean updateBlog(Blog blog);

    boolean deleteBlog(Long id, Long userId);
}
