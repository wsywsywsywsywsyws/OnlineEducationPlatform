package com.example.onlineeducationplatform.config;

import com.example.onlineeducationplatform.mapper.UserMapper;
import com.example.onlineeducationplatform.model.User;
import org.apache.shiro.authc.*;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.lang.util.ByteSource;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;
import org.springframework.beans.factory.annotation.Autowired;

public class CustomRealm extends AuthorizingRealm {

    @Autowired
    private UserMapper userMapper;

    // 授权：获取用户角色和权限
    @Override
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principals) {
        String username = (String) principals.getPrimaryPrincipal();
        User user = userMapper.selectByUsername(username);
        if (user == null) {
            return null; // 或抛出异常
        }

        SimpleAuthorizationInfo info = new SimpleAuthorizationInfo();
        // 添加角色
        info.addRoles(userMapper.selectRolesByUserId(user.getId()));
        // 添加权限
        info.addStringPermissions(userMapper.selectPermissionsByUserId(user.getId()));
        return info;
    }

    // 认证：验证用户名和密码
    @Override
    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken token) throws AuthenticationException {
        UsernamePasswordToken upToken = (UsernamePasswordToken) token;
        String username = upToken.getUsername();
        User user = userMapper.selectByUsername(username);

        if (user == null) {
            throw new UnknownAccountException("用户名不存在");
        }

        return new SimpleAuthenticationInfo(
                username,
                user.getPassword(),
                ByteSource.Util.bytes(username),
                getName()
        );
    }
}
