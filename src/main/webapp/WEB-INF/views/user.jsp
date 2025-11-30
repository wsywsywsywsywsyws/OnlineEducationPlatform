<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>用户详情</title>
</head>
<body>
<h1>用户详情</h1>
<table border="1">
    <tr>
        <td>用户ID</td>
        <td>${user.id}</td> <!-- 接收Controller传递的user对象属性 -->
    </tr>
    <tr>
        <td>用户名</td>
        <td>${user.username}</td>
    </tr>
    <tr>
        <td>密码</td>
        <td>${user.password}</td>
    </tr>
    <tr>
        <td>邮箱</td>
        <td>${user.email}</td>
    </tr>
</table>
</body>
</html>
