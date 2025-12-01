package com.example.onlineeducationplatform.controller;

import com.example.onlineeducationplatform.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
// 允许前端8089端口访问（与前端实际地址一致）
@CrossOrigin(origins = "http://localhost:8089")
public class LoginController {
    @Autowired
    private UserService userService;

    // 登录接口：接收用户名和密码，返回JWT
    @PostMapping("/api/login")
    public String login(
            @RequestParam String username,
            @RequestParam String password) {
        return userService.login(username, password);
    }
}
