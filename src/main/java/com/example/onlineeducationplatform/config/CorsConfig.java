package com.example.onlineeducationplatform.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // 适配上下文路径：ssm_project_war_exploded
        registry.addMapping("/ssm_project_war_exploded/**")
                .allowedOrigins("http://localhost:8089") // 前端实际地址
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // 必须包含OPTIONS（预检请求）
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }
}
