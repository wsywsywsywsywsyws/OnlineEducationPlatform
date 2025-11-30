package com.example.onlineeducationplatform.service;

import com.example.onlineeducationplatform.model.User;
import java.util.List;

public interface UserService {
    // 原有方法
    User getUserById(int id);
    void insertUser(User user);
    void updateUser(User user);
    void deleteUser(int id);

    // 新增：查询所有用户
    List<User> getAllUsers();
}