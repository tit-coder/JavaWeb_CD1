package com.fsoft.servlet;

import com.fsoft.dao.PersonalDAO;
import com.fsoft.entity.Personal;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/amend")
public class AmendServlet extends HttpServlet {
    private PersonalDAO dao = new PersonalDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        req.setAttribute("person", dao.getById(id));
        req.getRequestDispatcher("jsp/amend.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        String action = req.getParameter("action");

        if ("save".equals(action)) {
            Personal p = dao.getById(id);
            p.setFirstName(req.getParameter("firstName"));
            // set các field khác...
            dao.update(p);
        } else if ("delete".equals(action)) {
            dao.delete(id);
        }
        resp.sendRedirect("jsp/search.jsp");
    }
}