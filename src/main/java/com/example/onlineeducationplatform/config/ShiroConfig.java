package com.example.onlineeducationplatform.config;

import org.apache.shiro.authc.credential.HashedCredentialsMatcher;
import org.apache.shiro.mgt.SecurityManager;
import org.apache.shiro.spring.web.ShiroFilterFactoryBean;
import org.apache.shiro.web.mgt.DefaultWebSecurityManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.LinkedHashMap;
import java.util.Map;

@Configuration
public class ShiroConfig {
    // 1. 配置自定义Realm（指定密码加密算法）
    @Bean
    public CustomRealm customRealm() {
        CustomRealm realm = new CustomRealm();
        HashedCredentialsMatcher matcher = new HashedCredentialsMatcher();
        matcher.setHashAlgorithmName("SHA-256"); // 与存储密码时的算法一致
        matcher.setHashIterations(1024); // 加密次数
        realm.setCredentialsMatcher(matcher);
        return realm;
    }

    // 2. 配置SecurityManager
    @Bean
    public SecurityManager securityManager() {
        DefaultWebSecurityManager manager = new DefaultWebSecurityManager();
        manager.setRealm(customRealm());
        return manager;
    }

    // 3. 配置Shiro过滤器链
    @Bean
    public ShiroFilterFactoryBean shiroFilter(SecurityManager securityManager) {
        ShiroFilterFactoryBean filter = new ShiroFilterFactoryBean();
        filter.setSecurityManager(securityManager);
        // 登录页面（前端登录页路径）
        filter.setLoginUrl("/login.html");

        // 配置拦截规则：anon（匿名访问）、authc（需认证）
        Map<String, String> filterMap = new LinkedHashMap<>();
        filterMap.put("/api/login", "anon"); // 登录接口允许匿名访问
        filterMap.put("/api/admin/**", "authc,roles[ADMIN]"); // 管理员接口需ADMIN角色
        filterMap.put("/api/**", "authc"); // 其他接口需认证
        filter.setFilterChainDefinitionMap(filterMap);
        return filter;
    }
}
