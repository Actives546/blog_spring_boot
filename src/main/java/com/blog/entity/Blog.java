package com.blog.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 博客实体类
 * 对应数据库表 t_blog
 */
@Data
@TableName("t_blog")
public class Blog implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 博客主键ID，自增
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 博客标题
     */
    private String title;

    /**
     * 博客正文内容
     */
    private String content;

    /**
     * 博客摘要（用于列表展示）
     */
    private String summary;

    /**
     * 博客封面图片存储路径
     */
    private String cover;

    /**
     * 博客发布者的用户ID
     */
    private Long userId;

    /**
     * 博客状态（如：0-草稿，1-已发布，2-已隐藏等，具体依业务规则）
     */
    private Integer status;

    /**
     * 博客浏览量
     */
    private Integer views;

    /**
     * 博客点赞数
     */
    private Integer likes;

    /**
     * 博客创建时间，插入数据时自动填充
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 博客更新时间，插入和更新数据时自动填充
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 逻辑删除标识（0-未删除，1-已删除）
     */
    @TableLogic
    private Integer deleted;
}
