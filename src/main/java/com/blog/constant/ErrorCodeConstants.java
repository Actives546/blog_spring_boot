package com.blog.constant;

public final class ErrorCodeConstants {

    private ErrorCodeConstants() {
    }

    public static final Integer SUCCESS_CODE = 200;
    public static final String SUCCESS_MESSAGE = "操作成功";

    public static final Integer ERROR_CODE = 500;
    public static final String ERROR_MESSAGE = "系统异常，请稍后重试";

    public static final Integer PARAM_ERROR_CODE = 400;
    public static final String PARAM_ERROR_MESSAGE = "参数校验失败";

    public static final String USERNAME_OR_PASSWORD_EMPTY = "用户名或密码不能为空";
    public static final String USER_NOT_EXIST = "用户不存在";
    public static final String PASSWORD_ERROR = "密码错误";
    public static final String USER_INFO_EMPTY = "用户信息不能为空";
    public static final String USERNAME_EMPTY = "用户名不能为空";
    public static final String PASSWORD_EMPTY = "密码不能为空";
    public static final String USERNAME_EXIST = "用户名已存在";
    public static final String USER_ID_EMPTY = "用户ID不能为空";

    public static final String BLOG_ID_EMPTY = "博客ID不能为空";
    public static final String BLOG_NOT_EXIST = "博客不存在";
    public static final String BLOG_INFO_EMPTY = "博客信息不能为空";
    public static final String BLOG_TITLE_EMPTY = "博客标题不能为空";
    public static final String BLOG_CONTENT_EMPTY = "博客内容不能为空";
    public static final String BLOG_NO_PERMISSION_UPDATE = "无权修改该博客";
    public static final String BLOG_NO_PERMISSION_DELETE = "无权删除该博客";
}
