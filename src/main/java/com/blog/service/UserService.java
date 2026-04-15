package com.blog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.blog.entity.User;

/**
 * 用户业务逻辑接口
 * 继承MyBatis-Plus的IService接口，提供用户相关的基础CRUD及自定义业务操作
 */
public interface UserService extends IService<User> {

    /**
     * 用户登录验证
     * @param username 登录用户名
     * @param password 登录密码
     * @return 登录成功返回用户实体对象，登录失败返回null
     */
    User login(String username, String password);

    /**
     * 用户注册
     * @param user 待注册的用户实体信息
     * @return 注册成功返回true，注册失败返回false
     */
    boolean register(User user);

    /**
     * 根据用户名查询用户信息
     * @param username 用户名
     * @return 对应用户名的用户实体对象，不存在则返回null
     */
    User getByUsername(String username);

    /**
     * 更新用户信息
     * @param user 携带更新信息的用户实体对象
     * @return 更新成功返回true，更新失败返回false
     */
    boolean updateUserInfo(User user);
}
