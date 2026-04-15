package com.blog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.blog.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户表 Mapper 接口
 * 基于 MyBatis-Plus 提供的 BaseMapper 实现用户表的基础 CRUD 操作
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
}
