package com.example.onlineeducationplatform.service;

import com.example.onlineeducationplatform.model.User;

public interface UserService {
    // 用户登录，返回JWT令牌
    String login(String username, String password);
}