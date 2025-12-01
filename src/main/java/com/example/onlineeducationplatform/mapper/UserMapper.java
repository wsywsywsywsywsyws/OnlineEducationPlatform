package com.example.onlineeducationplatform.mapper;

import com.example.onlineeducationplatform.model.User;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface UserMapper {
    // 根据用户名查询用户（登录验证用）
    User selectByUsername(@Param("username") String username);

    // 根据用户ID查询角色
    List<String> selectRolesByUserId(@Param("userId") Integer userId);

    // 根据用户ID查询权限
    List<String> selectPermissionsByUserId(@Param("userId") Integer userId);
}
