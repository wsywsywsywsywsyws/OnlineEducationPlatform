package com.example.onlineeducationplatform.controller;

import com.example.onlineeducationplatform.model.User;
import com.example.onlineeducationplatform.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// 1. 新增 @CrossOrigin 注解：局部跨域（即使 web.xml 配置失效，此处也能兜底解决跨域）
// 去掉多余空格，明确属性名（兼容所有版本）
@CrossOrigin(origins = "http://localhost:8087", allowCredentials = "true")
// 2. @RestController 已包含 @Controller + @ResponseBody，自动返回 JSON，无需额外配置
@RestController
@RequestMapping("/users") // 接口根路径：/users
public class UserController {

    @Autowired
    private UserService userService;

    // 注意：若 Spring 版本较低，produces = "application/json" 可保留；若较高，可省略（默认返回 JSON）
    // 3. 获取所有用户：GET /users（前端核心调用接口）
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        try {
            List<User> users = userService.getAllUsers();
            // 手动添加跨域响应头（允许前端 8086 端口访问）
            HttpHeaders headers = new HttpHeaders();
            headers.add("Access-Control-Allow-Origin", "http://localhost:8086");
            headers.add("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
            headers.add("Access-Control-Allow-Headers", "*");
            headers.add("Access-Control-Allow-Credentials", "true");
            return new ResponseEntity<>(users, headers, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 4. 获取单个用户：GET /users/{id}
    @GetMapping("/{id}")
    public User getUserById(@PathVariable int id) {
        try {
            return userService.getUserById(id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // 5. 新增用户：POST /users（前端传递 JSON 格式用户数据）
    @PostMapping
    public String addUser(@RequestBody User user) {
        try {
            userService.insertUser(user);
            return "新增用户成功";
        } catch (Exception e) {
            e.printStackTrace(); // 打印异常，便于排查（如字段校验失败、数据库插入报错）
            return "新增用户失败：" + e.getMessage();
        }
    }

    // 6. 更新用户：PUT /users/{id}
    @PutMapping("/{id}")
    public String updateUser(@PathVariable int id, @RequestBody User user) {
        user.setId(id); // 确保路径 ID 与请求体 ID 一致
        try {
            userService.updateUser(user);
            return "更新用户成功";
        } catch (Exception e) {
            e.printStackTrace();
            return "更新用户失败：" + e.getMessage();
        }
    }

    // 7. 删除用户：DELETE /users/{id}
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable int id) {
        try {
            userService.deleteUser(id);
            return "删除用户成功";
        } catch (Exception e) {
            e.printStackTrace();
            return "删除用户失败：" + e.getMessage();
        }
    }
}