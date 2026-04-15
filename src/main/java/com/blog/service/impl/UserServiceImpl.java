package com.blog.service.impl;

import cn.hutool.crypto.digest.BCrypt;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.blog.constant.ErrorCodeConstants;
import com.blog.entity.User;
import com.blog.exception.BusinessException;
import com.blog.mapper.UserMapper;
import com.blog.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 用户服务实现类
 * 基于MyBatis-Plus的ServiceImpl实现，提供用户相关的业务逻辑
 *
 * @author blog system
 * @since 2024-01-01
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    /**
     * 用户登录
     * 校验用户名和密码，返回登录成功的用户信息（密码已清空）
     *
     * @param username 登录用户名
     * @param password 登录密码
     * @return 登录成功的用户信息
     * @throws BusinessException 当用户名/密码为空、用户不存在或密码错误时抛出
     */
    @Override
    public User login(String username, String password) {
        if (!StringUtils.hasText(username) || !StringUtils.hasText(password)) {
            throw new BusinessException(ErrorCodeConstants.USERNAME_OR_PASSWORD_EMPTY);
        }

        User user = getByUsername(username);
        if (user == null) {
            throw new BusinessException(ErrorCodeConstants.USER_NOT_EXIST);
        }

        if (!BCrypt.checkpw(password, user.getPassword())) {
            throw new BusinessException(ErrorCodeConstants.PASSWORD_ERROR);
        }

        // 清空密码，避免敏感信息泄露
        user.setPassword(null);
        return user;
    }

    /**
     * 用户注册
     * 校验用户信息合法性，加密密码，设置默认昵称（未提供时使用用户名）
     *
     * @param user 注册用户信息
     * @return 注册是否成功
     * @throws BusinessException 当用户信息为空、用户名/密码为空或用户名已存在时抛出
     */
    @Override
    public boolean register(User user) {
        if (user == null) {
            throw new BusinessException(ErrorCodeConstants.USER_INFO_EMPTY);
        }

        if (!StringUtils.hasText(user.getUsername())) {
            throw new BusinessException(ErrorCodeConstants.USERNAME_EMPTY);
        }

        if (!StringUtils.hasText(user.getPassword())) {
            throw new BusinessException(ErrorCodeConstants.PASSWORD_EMPTY);
        }

        // 检查用户名是否已被注册
        User existUser = getByUsername(user.getUsername());
        if (existUser != null) {
            throw new BusinessException(ErrorCodeConstants.USERNAME_EXIST);
        }

        // 使用BCrypt算法加密密码
        user.setPassword(BCrypt.hashpw(user.getPassword()));
        // 未设置昵称时，默认使用用户名作为昵称
        if (!StringUtils.hasText(user.getNickname())) {
            user.setNickname(user.getUsername());
        }

        return save(user);
    }

    /**
     * 根据用户名查询用户信息
     *
     * @param username 用户名
     * @return 用户信息（不存在时返回null）
     */
    @Override
    public User getByUsername(String username) {
        if (!StringUtils.hasText(username)) {
            return null;
        }

        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, username);
        return getOne(queryWrapper);
    }

    /**
     * 更新用户信息
     * 注意：禁止修改密码和用户名，会强制清空这两个字段以防止非法修改
     *
     * @param user 待更新的用户信息（必须包含用户ID）
     * @return 更新是否成功
     * @throws BusinessException 当用户信息为空、用户ID为空或用户不存在时抛出
     */
    @Override
    public boolean updateUserInfo(User user) {
        if (user == null || user.getId() == null) {
            throw new BusinessException(ErrorCodeConstants.USER_INFO_EMPTY);
        }

        // 检查待更新的用户是否存在
        User existUser = getById(user.getId());
        if (existUser == null) {
            throw new BusinessException(ErrorCodeConstants.USER_NOT_EXIST);
        }

        // 强制清空密码和用户名，禁止通过此方法修改
        user.setPassword(null);
        user.setUsername(null);
        return updateById(user);
    }
}
