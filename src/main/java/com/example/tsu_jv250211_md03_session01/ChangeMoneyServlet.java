package com.example.tsu_jv250211_md03_session01;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "change", value = "/change")
public class ChangeMoneyServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        RequestDispatcher requestDispatcher = req.getRequestDispatcher("/change.jsp");
        requestDispatcher.forward(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        double rate = Double.parseDouble(req.getParameter("rate"));
        double usd = Double.parseDouble(req.getParameter("usd"));
        double total = rate * usd;
        req.setAttribute("rate" , rate);
        req.setAttribute("usd" , usd);
        req.setAttribute("total" , total);
        RequestDispatcher requestDispatcher = req.getRequestDispatcher("/change.jsp");
        requestDispatcher.forward(req,resp);



    }
}
