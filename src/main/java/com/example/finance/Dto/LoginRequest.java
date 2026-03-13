package com.example.finance.Dto;

import lombok.Data;

@Data
public class LoginRequest {
    /**
     * 登录请求的数据传输对象，封装前端传入的用户名和密码
     */
    private String username;
    private String password;
}
