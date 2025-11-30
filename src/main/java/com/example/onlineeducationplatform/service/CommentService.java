package com.example.onlineeducationplatform.service;

import com.example.onlineeducationplatform.model.Comment;

import java.util.List;

// Service层接口，定义业务逻辑
public interface CommentService {
    // 新增评论
    boolean addComment(Comment comment);

    // 根据用户ID查询评论
    List<Comment> getCommentsByUserId(Integer userId);

    // 查询所有评论
    List<Comment> getAllComments();
}
