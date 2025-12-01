package com.example.onlineeducationplatform.mapper;

import com.example.onlineeducationplatform.model.Comment;
import java.util.List;

public interface CommentMapper {
    // 关键：insert方法返回int（影响的行数）
    int insertComment(Comment comment);  // 修正返回值为int

    List<Comment> selectCommentsByUserId(Integer userId);

    List<Comment> selectAllComments();
}
