package com.example.tsu_jv250211_md03_session01;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "user", value = "/user")
public class UserServlet  extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("id", 1);
        request.setAttribute("name", "Hào");
        request.setAttribute("email", "hao@gmail.com");
        request.setAttribute("age", 19);
        request.getRequestDispatcher("/user.jsp").forward(request, response);
    }
}
