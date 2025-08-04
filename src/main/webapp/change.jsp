

<%--
  Created by IntelliJ IDEA.
  User: user
  Date: 2025/08/02
  Time: 0:31
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>CHANGE MONEY</title>
</head>
<body>
<h1> Chuyển đổi từ USD sang VND</h1>
<form action = "/change" method="post">
    <label >Nhập số tiền USD:</label>
    <input type="text"  name="usd" required>
    <br>
    <label >Nhập giá quy đổi:</label>
    <input type="text" name="rate" required>
    <br>
    <button style="background-color: blue; color: white; left: 150px"> Gửi</button>
</form>

<div border:1>
    <p>RATE: ${rate}</p>
    <p>USD: ${usd}</p>
    <p>VND: ${total}</p>
</div>
</body>
</html>
