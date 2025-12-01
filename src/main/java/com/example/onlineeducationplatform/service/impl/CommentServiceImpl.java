package com.example.onlineeducationplatform.service.impl;

import com.example.onlineeducationplatform.mapper.CommentMapper;
import com.example.onlineeducationplatform.model.Comment;
import com.example.onlineeducationplatform.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

// Service层实现类，注入DAO层，实现业务逻辑
@Service
public class CommentServiceImpl implements CommentService {

    // 注入CommentMapper（MyBatis自动生成代理类）
    @Autowired
    private CommentMapper commentMapper;  // 确保注入成功（无红线报错）

    @Override
    public boolean addComment(Comment comment) {
        // 调用DAO层新增方法，返回影响行数 >0 则成功
        // 注意：需保证commentMapper.insertComment返回int类型
        int rows = commentMapper.insertComment(comment);
        return rows > 0;  // 明确赋值后判断，避免语法歧义
    }

    @Override
    public List<Comment> getCommentsByUserId(Integer userId) {
        // 调用DAO层查询方法
        return commentMapper.selectCommentsByUserId(userId);
    }

    @Override
    public List<Comment> getAllComments() {
        // 调用DAO层查询所有方法
        return commentMapper.selectAllComments();
    }
}
