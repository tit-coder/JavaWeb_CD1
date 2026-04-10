package com.fsoft.cms.controller;

import com.fsoft.cms.dao.MemberDAO;
import com.fsoft.cms.model.Member;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        MemberDAO dao = new MemberDAO();
        try {
            Member member = dao.login(email, password);
            if (member != null) {
                HttpSession session = request.getSession();
                session.setAttribute("USER", member); // Lưu user vào session
                response.sendRedirect("view-content.jsp");
            } else {
                request.setAttribute("error", "Invalid Email or Password");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
}