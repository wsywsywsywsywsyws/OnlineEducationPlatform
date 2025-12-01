package com.example.onlineeducationplatform.util;

import org.apache.shiro.crypto.hash.SimpleHash;

// 测试类中执行，生成加密密码（salt为用户名）
public class PasswordEncoderTest {
    public static void main(String[] args) {
        String username = "admin"; // 用户名（作为salt）
        String password = "123456"; // 原始密码
        SimpleHash hash = new SimpleHash("SHA-256", password, username, 1024);
        System.out.println("加密后密码：" + hash.toHex()); // 更新到users表的password字段
    }
}
