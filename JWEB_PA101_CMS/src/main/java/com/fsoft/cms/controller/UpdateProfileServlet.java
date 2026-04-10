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

@WebServlet("/updateProfile")
public class UpdateProfileServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Member currentUser = (Member) session.getAttribute("USER");

        if (currentUser == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            String firstname = request.getParameter("firstname");
            String lastname = request.getParameter("lastname");
            String phone = request.getParameter("phone");
            String description = request.getParameter("description");

            // Cập nhật thông tin
            currentUser.setFirstname(firstname);
            currentUser.setLastname(lastname);
            currentUser.setPhone(phone);
            currentUser.setDescription(description);

            MemberDAO dao = new MemberDAO();
            boolean success = dao.updateMember(currentUser);

            if (success) {
                session.setAttribute("USER", currentUser); // Cập nhật lại session
                request.setAttribute("message", "Cập nhật profile thành công!");
            } else {
                request.setAttribute("error", "Cập nhật thất bại!");
            }

            request.getRequestDispatcher("edit-profile.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Có lỗi xảy ra: " + e.getMessage());
            request.getRequestDispatcher("edit-profile.jsp").forward(request, response);
        }
    }
}