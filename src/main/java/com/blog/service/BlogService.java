package com.blog.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.entity.Blog;

/**
 * 博客业务逻辑接口
 */
public interface BlogService extends IService<Blog> {

    /**
     * 分页查询博客列表
     * @param pageNum 页码
     * @param pageSize 每页显示数量
     * @param userId 用户ID（可选，用于查询指定用户的博客）
     * @return 分页后的博客数据
     */
    Page<Blog> getBlogPage(Integer pageNum, Integer pageSize, Long userId);

    /**
     * 获取博客详情信息
     * @param id 博客ID
     * @return 博客详情实体对象
     */
    Blog getBlogDetail(Long id);

    /**
     * 发布新博客
     * @param blog 待发布的博客实体对象
     * @return 发布是否成功
     */
    boolean publishBlog(Blog blog);

    /**
     * 更新已有博客
     * @param blog 待更新的博客实体对象
     * @return 更新是否成功
     */
    boolean updateBlog(Blog blog);

    /**
     * 删除博客（需校验操作用户权限）
     * @param id 待删除的博客ID
     * @param userId 操作用户ID（用于权限校验）
     * @return 删除是否成功
     */
    boolean deleteBlog(Long id, Long userId);
}
