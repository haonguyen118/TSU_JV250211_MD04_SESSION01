package com.example.tsu_jv250211_md03_session01;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "login", value = "/login")
public class LoginServlet extends HttpServlet {
    private final List<User> users = new ArrayList<>();
    @Override
    public void init () throws ServletException {
        users.add(new User("Nguyen Thi Hao", "123456"));
        users.add(new User("Nguyen Thanh Cong", "654321"));
    }
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        RequestDispatcher requestDispatcher = req.getRequestDispatcher("/login.jsp");
        requestDispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
String name = req.getParameter("name");
String password = req.getParameter("password");
if((name.equalsIgnoreCase("Nguyen Thi Hao")
        && password.equalsIgnoreCase("123456"))
        || name.equalsIgnoreCase("Nguyen Thanh Cong")
        && password.equalsIgnoreCase("654321")) {
    RequestDispatcher requestDispatcher = req.getRequestDispatcher("/home.jsp");
    requestDispatcher.forward(req, resp);
}else {
    req.setAttribute("name", name);
    req.setAttribute("password", password);
    req.setAttribute("message","USER or PASSWORD INCORRECT");
    RequestDispatcher requestDispatcher = req.getRequestDispatcher("/login.jsp");
    requestDispatcher.forward(req, resp);
}
    }
}

