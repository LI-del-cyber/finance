package com.example.finance.Dto;

import lombok.Data;

@Data
public class LoginResponse {
    private boolean success;   // 是否登录成功
    private String message;    // 提示信息
    private Long userId;       // 用户 ID
    private String username;   // 用户名

    // 静态工厂方法，创建成功响应
    public static LoginResponse success(Long userId, String username) {
        LoginResponse resp = new LoginResponse();
        resp.setSuccess(true);
        resp.setMessage("登录成功");
        resp.setUserId(userId);
        resp.setUsername(username);
        return resp;
    }

    // 静态工厂方法，创建失败响应
    public static LoginResponse failure(String message) {
        LoginResponse resp = new LoginResponse();
        resp.setSuccess(false);
        resp.setMessage(message);
        return resp;
    }
}
