package com.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.constant.ErrorCodeConstants;
import com.blog.entity.Blog;
import com.blog.enums.BlogStatusEnum;
import com.blog.exception.BusinessException;
import com.blog.mapper.BlogMapper;
import com.blog.service.BlogService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class BlogServiceImpl extends ServiceImpl<BlogMapper, Blog> implements BlogService {

    private static final int DEFAULT_PAGE_NUM = 1;
    private static final int DEFAULT_PAGE_SIZE = 10;
    private static final int DEFAULT_VIEWS = 0;
    private static final int DEFAULT_LIKES = 0;

    @Override
    public Page<Blog> getBlogPage(Integer pageNum, Integer pageSize, Long userId) {
        if (pageNum == null || pageNum < 1) {
            pageNum = DEFAULT_PAGE_NUM;
        }
        if (pageSize == null || pageSize < 1) {
            pageSize = DEFAULT_PAGE_SIZE;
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
            throw new BusinessException(ErrorCodeConstants.BLOG_ID_EMPTY);
        }

        Blog blog = getById(id);
        if (blog == null) {
            throw new BusinessException(ErrorCodeConstants.BLOG_NOT_EXIST);
        }

        if (blog.getViews() == null) {
            blog.setViews(DEFAULT_VIEWS);
        }
        blog.setViews(blog.getViews() + 1);
        updateById(blog);

        return blog;
    }

    @Override
    public boolean publishBlog(Blog blog) {
        if (blog == null) {
            throw new BusinessException(ErrorCodeConstants.BLOG_INFO_EMPTY);
        }

        if (!StringUtils.hasText(blog.getTitle())) {
            throw new BusinessException(ErrorCodeConstants.BLOG_TITLE_EMPTY);
        }

        if (!StringUtils.hasText(blog.getContent())) {
            throw new BusinessException(ErrorCodeConstants.BLOG_CONTENT_EMPTY);
        }

        if (blog.getUserId() == null) {
            throw new BusinessException(ErrorCodeConstants.USER_ID_EMPTY);
        }

        if (blog.getStatus() == null) {
            blog.setStatus(BlogStatusEnum.PUBLISHED.getCode());
        }
        if (blog.getViews() == null) {
            blog.setViews(DEFAULT_VIEWS);
        }
        if (blog.getLikes() == null) {
            blog.setLikes(DEFAULT_LIKES);
        }

        return save(blog);
    }

    @Override
    public boolean updateBlog(Blog blog) {
        if (blog == null || blog.getId() == null) {
            throw new BusinessException(ErrorCodeConstants.BLOG_INFO_EMPTY);
        }

        Blog existBlog = getById(blog.getId());
        if (existBlog == null) {
            throw new BusinessException(ErrorCodeConstants.BLOG_NOT_EXIST);
        }

        if (blog.getUserId() != null && !blog.getUserId().equals(existBlog.getUserId())) {
            throw new BusinessException(ErrorCodeConstants.BLOG_NO_PERMISSION_UPDATE);
        }

        return updateById(blog);
    }

    @Override
    public boolean deleteBlog(Long id, Long userId) {
        if (id == null) {
            throw new BusinessException(ErrorCodeConstants.BLOG_ID_EMPTY);
        }

        Blog blog = getById(id);
        if (blog == null) {
            throw new BusinessException(ErrorCodeConstants.BLOG_NOT_EXIST);
        }

        if (userId != null && !userId.equals(blog.getUserId())) {
            throw new BusinessException(ErrorCodeConstants.BLOG_NO_PERMISSION_DELETE);
        }

        return removeById(id);
    }
}
