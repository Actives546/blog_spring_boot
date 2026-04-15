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

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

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

        user.setPassword(null);
        return user;
    }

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

        User existUser = getByUsername(user.getUsername());
        if (existUser != null) {
            throw new BusinessException(ErrorCodeConstants.USERNAME_EXIST);
        }

        user.setPassword(BCrypt.hashpw(user.getPassword()));
        if (!StringUtils.hasText(user.getNickname())) {
            user.setNickname(user.getUsername());
        }

        return save(user);
    }

    @Override
    public User getByUsername(String username) {
        if (!StringUtils.hasText(username)) {
            return null;
        }

        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, username);
        return getOne(queryWrapper);
    }

    @Override
    public boolean updateUserInfo(User user) {
        if (user == null || user.getId() == null) {
            throw new BusinessException(ErrorCodeConstants.USER_INFO_EMPTY);
        }

        User existUser = getById(user.getId());
        if (existUser == null) {
            throw new BusinessException(ErrorCodeConstants.USER_NOT_EXIST);
        }

        user.setPassword(null);
        user.setUsername(null);
        return updateById(user);
    }
}
