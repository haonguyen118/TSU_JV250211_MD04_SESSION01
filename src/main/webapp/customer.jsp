<%@ page import="java.util.List" %>
<%@ page import="com.example.tsu_jv250211_md03_session01.Customer" %><%--
  Created by IntelliJ IDEA.
  User: user
  Date: 2025/08/01
  Time: 23:38
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>CustomerList</title>
    <style>

        table {
            width: 50%;
            border: 2px solid black;
            padding: 10px;
            ceiling: 1px;
        }

        th, td {
            border: 1px solid gray;
            text-align: center;
           padding: 10px;

        }
        th{
            background-color: darkblue;
            color: white;
        }
        image{
            border-radius: 50%;
            border: 1px solid blueviolet;
        }
    </style>
</head>
<body>
<h1>CUSTOMER LIST</h1>
<table>
    <thead>
    <th>STT</th>
    <th>TÊN</th>
    <th>NGÀY SINH</th>
    <th>ĐỊA CHỈ</th>
    <th>ẢNH</th>
    </thead>
    <tbody>
    <%
        List<Customer> customerList = (List<Customer>) request.getAttribute("customerList");
        if (customerList != null) {
            int index = 1;
            for (Customer customer : customerList) {
    %>
    <tr>
        <td><%= index++%>
        </td>
        <td><%= customer.getName()%>
        </td>
        <td><%= customer.getBirthDate()%>
        </td>
        <td><%= customer.getAddress()%>
        </td>
        <td><img width="100" height="100" src="<%= customer.getImage()%>" alt="not found"></td>
    </tr>
    <%
        }
    } else {
    %>
    <tr>
        <td> Không tìm thấy khách hàng</td>
    </tr>

    <%
        }
    %>
    </tbody>
</table>


</body>
</html>
