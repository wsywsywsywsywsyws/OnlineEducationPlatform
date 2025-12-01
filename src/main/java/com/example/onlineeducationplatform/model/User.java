package com.example.onlineeducationplatform.model;

public class User {
    private Integer id;
    private String username; // 与数据库users表字段一致
    private String password; // 加密存储的密码
    // Getter和Setter
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}