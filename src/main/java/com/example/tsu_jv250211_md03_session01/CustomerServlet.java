package com.example.tsu_jv250211_md03_session01;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "customer", value = "/customer")

public class CustomerServlet extends HttpServlet {
    private final List<Customer> customerList = new ArrayList<Customer>();
    @Override
    public void init() throws ServletException {
        customerList.add(new Customer(1,"Nguyễn Thị Hào", LocalDate.of(1999,8,11),"Hà Nội","https://tse1.mm.bing.net/th/id/OIP.BMR6YD2oFALrUp-3fa3OVAHaEo?rs=1&pid=ImgDetMain&o=7&rm=3"));
        customerList.add(new Customer(2,"Nguyễn Văn Sang",LocalDate.of(1984,1,9),"Vĩnh Phúc","https://phunugioi.com/wp-content/uploads/2020/02/hinh-anh-dep-thien-nhien.jpg"));
        customerList.add(new Customer(3,"Nguyễn Thị Khánh Thy",LocalDate.of(2014,12,29),"Hà Nội","https://scr.vn/wp-content/uploads/2020/07/H%C3%ACnh-%E1%BA%A3nh-phong-c%E1%BA%A3nh-y%C3%AAn-b%C3%ACnh.jpg"));
        customerList.add(new Customer(4,"Nguyễn Thành Công", LocalDate.of(2018,05,16),"Vĩnh Phúc","https://img.thuthuatphanmem.vn/uploads/2018/10/08/hinh-anh-tranh-phong-canh-dep_093819984.jpg"));

    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("customerList",customerList);
        req.getRequestDispatcher("customer.jsp").forward(req,resp);

    }
}
