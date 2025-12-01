package com.example.onlineeducationplatform.controller;

import org.apache.shiro.authz.annotation.RequiresRoles;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    // 仅ADMIN角色可访问
    @GetMapping("/users")
    @RequiresRoles("ADMIN")
    public String getAllUsers() {
        return "管理员查询用户列表成功";
    }
}
