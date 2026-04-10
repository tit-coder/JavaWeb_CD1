package com.fsoft.servlet;

import com.fsoft.dao.PersonalDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/search")
public class SearchServlet extends HttpServlet {
    private PersonalDAO dao = new PersonalDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("firstName");
        req.setAttribute("list", dao.searchByFirstName(name));
        req.getRequestDispatcher("jsp/search.jsp").forward(req, resp);
    }
}