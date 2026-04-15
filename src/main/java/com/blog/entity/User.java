package com.blog.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 用户实体类
 * 对应数据库表 t_user
 */
@Data
@TableName("t_user")
public class User implements Serializable {

    /** 序列化版本号，用于反序列化时验证版本一致性 */
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     * 采用数据库自增策略生成
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 用户名（登录账号） */
    private String username;

    /** 密码（加密存储，禁止明文存储） */
    private String password;

    /** 用户昵称 */
    private String nickname;

    /** 用户头像URL地址 */
    private String avatar;

    /** 用户邮箱地址 */
    private String email;

    /** 用户手机号码 */
    private String phone;

    /** 用户个人简介 */
    private String introduction;

    /**
     * 记录创建时间
     * 插入数据时由MyBatis-Plus自动填充
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 记录更新时间
     * 插入和更新数据时由MyBatis-Plus自动填充
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 逻辑删除标记
     * 取值：0-未删除，1-已删除
     * 由MyBatis-Plus的@TableLogic注解管理逻辑删除逻辑
     */
    @TableLogic
    private Integer deleted;
}
