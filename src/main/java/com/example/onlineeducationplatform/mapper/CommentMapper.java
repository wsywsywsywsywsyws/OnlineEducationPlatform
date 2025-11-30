package com.example.onlineeducationplatform.mapper;

import com.example.onlineeducationplatform.model.Comment;
import org.springframework.stereotype.Repository;
import java.util.List;

// DAO层接口，对应MyBatis的SQL映射
@Repository
public interface CommentMapper {
    // 新增评论
    int insertComment(Comment comment);

    // 根据用户ID查询评论
    List<Comment> selectCommentsByUserId(Integer userId);

    // 查询所有评论
    List<Comment> selectAllComments();
}
