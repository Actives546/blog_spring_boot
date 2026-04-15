package com.blog.controller;

import com.blog.common.Result;
import com.blog.entity.User;
import com.blog.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result<User> login(@RequestParam @NotBlank(message = "用户名不能为空") String username,
                               @RequestParam @NotBlank(message = "密码不能为空") String password) {
        User user = userService.login(username, password);
        return Result.success(user);
    }

    @PostMapping("/register")
    public Result<Boolean> register(@RequestBody @Valid User user) {
        boolean result = userService.register(user);
        return Result.success(result);
    }
}
