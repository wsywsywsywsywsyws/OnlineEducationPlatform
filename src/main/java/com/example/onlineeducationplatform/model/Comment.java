package com.example.onlineeducationplatform.model;

import java.util.Date;

public class Comment {
    private Integer id;
    private Integer userId; // 对应数据库的user_id
    private String content;
    private Date createTime; // 对应数据库的create_time

    // 必须提供无参构造器（MyBatis反射需要）
    public Comment() {}

    // Getter和Setter方法
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
}