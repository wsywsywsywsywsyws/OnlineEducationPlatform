package com.example.onlineeducationplatform.model;

public class User {
    private Integer id;
    private String username;
    private String password;
    private String email;

    // 构造方法（无参+全参）
    public User() {}
    public User(Integer id, String username, String password, String email) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.email = email;
    }

    // Getter和Setter方法（必须，MyBatis需要通过Setter注入数据）
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}