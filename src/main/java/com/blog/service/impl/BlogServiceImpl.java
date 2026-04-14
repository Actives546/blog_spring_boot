package com.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.entity.Blog;
import com.blog.exception.BusinessException;
import com.blog.mapper.BlogMapper;
import com.blog.service.BlogService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class BlogServiceImpl extends ServiceImpl<BlogMapper, Blog> implements BlogService {

    @Override
    public Page<Blog> getBlogPage(Integer pageNum, Integer pageSize, Long userId) {
        if (pageNum == null || pageNum < 1) {
            pageNum = 1;
        }
        if (pageSize == null || pageSize < 1) {
            pageSize = 10;
        }

        Page<Blog> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Blog> queryWrapper = new LambdaQueryWrapper<>();

        if (userId != null) {
            queryWrapper.eq(Blog::getUserId, userId);
        }

        queryWrapper.orderByDesc(Blog::getCreateTime);
        return page(page, queryWrapper);
    }

    @Override
    public Blog getBlogDetail(Long id) {
        if (id == null) {
            throw new BusinessException("博客ID不能为空");
        }

        Blog blog = getById(id);
        if (blog == null) {
            throw new BusinessException("博客不存在");
        }

        if (blog.getViews() == null) {
            blog.setViews(0);
        }
        blog.setViews(blog.getViews() + 1);
        updateById(blog);

        return blog;
    }

    @Override
    public boolean publishBlog(Blog blog) {
        if (blog == null) {
            throw new BusinessException("博客信息不能为空");
        }

        if (!StringUtils.hasText(blog.getTitle())) {
            throw new BusinessException("博客标题不能为空");
        }

        if (!StringUtils.hasText(blog.getContent())) {
            throw new BusinessException("博客内容不能为空");
        }

        if (blog.getUserId() == null) {
            throw new BusinessException("用户ID不能为空");
        }

        if (blog.getStatus() == null) {
            blog.setStatus(1);
        }
        if (blog.getViews() == null) {
            blog.setViews(0);
        }
        if (blog.getLikes() == null) {
            blog.setLikes(0);
        }

        return save(blog);
    }

    @Override
    public boolean updateBlog(Blog blog) {
        if (blog == null || blog.getId() == null) {
            throw new BusinessException("博客信息不能为空");
        }

        Blog existBlog = getById(blog.getId());
        if (existBlog == null) {
            throw new BusinessException("博客不存在");
        }

        if (blog.getUserId() != null && !blog.getUserId().equals(existBlog.getUserId())) {
            throw new BusinessException("无权修改该博客");
        }

        return updateById(blog);
    }

    @Override
    public boolean deleteBlog(Long id, Long userId) {
        if (id == null) {
            throw new BusinessException("博客ID不能为空");
        }

        Blog blog = getById(id);
        if (blog == null) {
            throw new BusinessException("博客不存在");
        }

        if (userId != null && !userId.equals(blog.getUserId())) {
            throw new BusinessException("无权删除该博客");
        }

        return removeById(id);
    }
}
