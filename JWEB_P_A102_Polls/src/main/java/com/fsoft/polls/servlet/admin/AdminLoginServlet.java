package com.fsoft.polls.servlet.admin;

import com.fsoft.polls.dao.AccountDAO;
import com.fsoft.polls.model.Account;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(urlPatterns = "/admin/login")
public class AdminLoginServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/views/admin/login.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // Trim để tránh khoảng trắng thừa
        if (username != null) username = username.trim();
        if (password != null) password = password.trim();

        Account acc = new AccountDAO().login(username, password);

        if (acc != null) {
            // Set session
            HttpSession session = request.getSession();
            session.setAttribute("admin", acc);
            session.setMaxInactiveInterval(30 * 60); // 30 phút

            // Redirect về trang admin
            response.sendRedirect(request.getContextPath() + "/admin/polls");
        } else {
            // Trả về lỗi
            request.setAttribute("error", "Sai username hoặc password!");
            request.getRequestDispatcher("/views/admin/login.jsp").forward(request, response);
        }
    }
}