package com.fsoft.cms.controller;

import com.fsoft.cms.dao.MemberDAO;
import com.fsoft.cms.model.Member;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Lấy dữ liệu từ form register.jsp [cite: 81]
        String user = request.getParameter("username");
        String email = request.getParameter("email");
        String pass = request.getParameter("password");

        Member member = new Member();
        member.setUsername(user);
        member.setEmail(email);
        member.setPassword(pass);

        MemberDAO dao = new MemberDAO();
        try {
            if(dao.registerMember(member)) {
                response.sendRedirect("login.jsp"); // Đăng ký xong về trang Login [cite: 100]
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
}