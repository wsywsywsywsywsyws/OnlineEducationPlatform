package com.example.onlineeducationplatform.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class CorsFilterConfig {

    @Bean
    public CorsFilter corsFilter() {
        // 1. 配置跨域规则
        CorsConfiguration config = new CorsConfiguration();
        config.addAllowedOrigin("http://localhost:8089"); // 前端实际地址
        config.addAllowedMethod("*"); // 允许所有请求方法（包含OPTIONS）
        config.addAllowedHeader("*"); // 允许所有请求头
        config.setAllowCredentials(true); // 允许携带Cookie
        config.setMaxAge(3600L); // 预检请求缓存1小时

        // 2. 配置路径匹配规则（包含上下文路径）
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config); // 对所有路径生效
        source.registerCorsConfiguration("/ssm_project_war_exploded/**", config); // 适配上下文路径

        // 3. 返回过滤器（优先级高于Shiro过滤器）
        return new CorsFilter(source);
    }
}
