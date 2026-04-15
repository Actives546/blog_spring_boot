package com.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.constant.CommonConstants;
import com.blog.constant.ErrorCodeConstants;
import com.blog.entity.Blog;
import com.blog.enums.BlogStatusEnum;
import com.blog.exception.BusinessException;
import com.blog.mapper.BlogMapper;
import com.blog.service.BlogService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 博客服务实现类
 * 实现博客的增删改查及业务逻辑处理
 */
@Service
public class BlogServiceImpl extends ServiceImpl<BlogMapper, Blog> implements BlogService {

    /**
     * 分页查询博客列表
     * @param pageNum 页码（默认1）
     * @param pageSize 每页数量（默认10）
     * @param userId 用户ID（可选，用于查询指定用户的博客）
     * @return 博客分页结果
     */
    @Override
    public Page<Blog> getBlogPage(Integer pageNum, Integer pageSize, Long userId) {
        if (pageNum == null || pageNum < 1) {
            pageNum = CommonConstants.DEFAULT_PAGE_NUM;
        }
        if (pageSize == null || pageSize < 1) {
            pageSize = CommonConstants.DEFAULT_PAGE_SIZE;
        }

        Page<Blog> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Blog> queryWrapper = new LambdaQueryWrapper<>();

        if (userId != null) {
            queryWrapper.eq(Blog::getUserId, userId);
        }

        queryWrapper.orderByDesc(Blog::getCreateTime);
        return page(page, queryWrapper);
    }

    /**
     * 获取博客详情
     * 同时增加博客浏览量
     * @param id 博客ID
     * @return 博客详情
     */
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
            blog.setViews(CommonConstants.DEFAULT_VIEWS);
        }
        blog.setViews(blog.getViews() + 1);
        updateById(blog);

        return blog;
    }

    /**
     * 发布博客
     * 校验必填参数并设置默认值
     * @param blog 博客信息
     * @return 是否发布成功
     */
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
            blog.setViews(CommonConstants.DEFAULT_VIEWS);
        }
        if (blog.getLikes() == null) {
            blog.setLikes(CommonConstants.DEFAULT_LIKES);
        }

        return save(blog);
    }

    /**
     * 更新博客
     * 校验博客存在性和操作权限
     * @param blog 待更新的博客信息
     * @return 是否更新成功
     */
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

    /**
     * 删除博客
     * 校验博客存在性和操作权限
     * @param id 博客ID
     * @param userId 操作人ID（用于权限校验）
     * @return 是否删除成功
     */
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
