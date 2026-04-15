package com.blog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.blog.entity.Blog;
import org.apache.ibatis.annotations.Mapper;

/**
 * 博客数据访问层接口
 * 基于MyBatis-Plus的BaseMapper实现基础CRUD操作
 */
@Mapper
public interface BlogMapper extends BaseMapper<Blog> {
}
