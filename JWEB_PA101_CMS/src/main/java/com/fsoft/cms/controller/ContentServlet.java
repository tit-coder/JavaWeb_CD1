package com.fsoft.cms.controller;

import com.fsoft.cms.dao.ContentDAO;
import com.fsoft.cms.model.Content;
import com.fsoft.cms.model.Member;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/ContentServlet")
public class ContentServlet extends HttpServlet {

    private static final Gson gson = new GsonBuilder()
            .setDateFormat("yyyy-MM-dd HH:mm:ss")
            .create();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        ContentDAO dao = new ContentDAO();
        PrintWriter out = response.getWriter();

        try {
            List<Content> list = dao.getAllContent();

            String json = gson.toJson(list);
            out.print(json);
            out.flush();

            // In ra console để debug
            System.out.println("=== ContentServlet Debug ===");
            System.out.println("Số bản ghi: " + list.size());
            System.out.println("JSON trả về: " + json);

        } catch (Exception e) {
            e.printStackTrace();
            // Trả về mảng rỗng nếu lỗi
            out.print("[]");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Member user = (Member) session.getAttribute("USER");

        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Content content = new Content();
        content.setTitle(request.getParameter("title"));
        content.setBrief(request.getParameter("brief"));
        content.setContent(request.getParameter("content"));
        content.setAuthorId(user.getId());

        ContentDAO dao = new ContentDAO();
        try {
            if (dao.addContent(content)) {
                response.sendRedirect("view-content.jsp");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}