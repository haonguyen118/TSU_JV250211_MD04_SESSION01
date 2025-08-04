<%--
  Created by IntelliJ IDEA.
  User: user
  Date: 2025/08/04
  Time: 0:11
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Login</title>
    <style>
        form {
            width: 400px;
            height: 300px;
            box-shadow: rgba(0, 0, 0, 0.16) 0px 1px 4px, rgb(51, 51, 51) 0px 0px 0px 3px;
        }

        input {
            width: 300px;
            height: 50px;
            margin-bottom: 20px;
            margin-left: 50px;
        }

        button {
            width: 300px;
            height: 50px;
            background-color: blue;
            color: white;
            margin-bottom: 20px;
            margin-left: 50px;
        }

        h1 {
            text-align: center;
        }
    </style>
</head>
<body>
<%
    String message = request.getAttribute("message") != null ? (String) request.getAttribute("message") : "";
    if (!message.isEmpty()) {
%>
<h2><%= message%>
</h2>
<%
    }
%>
<form action="login" method="post">
    <h1> ĐĂNG NHẬP</h1>
    <input name="name" type="text" placeholder="Tên đăng nhập" value="<%= request.getAttribute("name")!= null? request.getAttribute("name"):""%>">
    <br>
    <input name="password" type="text" placeholder="Mật khẩu" value="<%= request.getAttribute("password") !=null?request.getAttribute("password"):""%>">
    <button type="submit">Đăng nhập</button>
</form>
</body>
</html>
