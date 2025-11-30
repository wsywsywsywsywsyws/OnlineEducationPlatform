package com.example.onlineeducationplatform.model;

import java.util.Date;

// 评论实体类，与数据库comment表字段对应
public class Comment {
    // 主键ID
    private Integer id;
    // 评论所属用户ID（关联user表）
    private Integer userId;
    // 评论内容
    private String content;
    // 评论时间
    private Date createTime;

    // Getter和Setter方法（必须，MyBatis映射需要）
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
}