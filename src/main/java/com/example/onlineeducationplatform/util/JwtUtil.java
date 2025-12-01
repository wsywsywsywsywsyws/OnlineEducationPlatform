package com.example.onlineeducationplatform.util;

import io.jsonwebtoken.*;
import java.util.Date;

public class JwtUtil {
    // 密钥（生产环境建议用环境变量存储）
    private static final String SECRET = "online-education-platform-secret-key";
    // 令牌有效期：2小时
    private static final long EXPIRATION = 7200000;

    // 生成JWT令牌
    public static String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(SignatureAlgorithm.HS256, SECRET)
                .compact();
    }

    // 从令牌中获取用户名
    public static String getUsername(String token) {
        return Jwts.parser().setSigningKey(SECRET)
                .parseClaimsJws(token).getBody().getSubject();
    }

    // 验证令牌有效性
    public static boolean validateToken(String token) {
        try {
            Jwts.parser().setSigningKey(SECRET).parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
}
