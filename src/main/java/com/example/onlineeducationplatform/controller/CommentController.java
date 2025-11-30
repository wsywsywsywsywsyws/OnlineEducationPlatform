package com.example.onlineeducationplatform.controller;

import com.example.onlineeducationplatform.model.Comment;
import com.example.onlineeducationplatform.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// RESTful接口控制器，返回JSON数据
@RestController
@RequestMapping("/comments") // 接口根路径：/comments
public class CommentController {

    // 注入CommentService
    @Autowired
    private CommentService commentService;

    // 1. 新增评论：POST请求，路径/comments
    @PostMapping
    public String addComment(@RequestBody Comment comment) {
        // 调用Service层新增方法
        boolean success = commentService.addComment(comment);
        return success ? "评论新增成功" : "评论新增失败";
    }

    // 2. 根据用户ID查询评论：GET请求，路径/comments/user/{userId}
    @GetMapping("/user/{userId}")
    public List<Comment> getCommentsByUserId(@PathVariable Integer userId) {
        // 调用Service层查询方法，返回评论列表
        return commentService.getCommentsByUserId(userId);
    }

    // 3. 查询所有评论：GET请求，路径/comments
    @GetMapping
    public List<Comment> getAllComments() {
        // 调用Service层查询所有方法，返回所有评论
        return commentService.getAllComments();
    }
}
