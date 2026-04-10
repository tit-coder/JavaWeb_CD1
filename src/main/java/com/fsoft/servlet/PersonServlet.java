package com.fsoft.servlet;

import com.fsoft.dao.PersonalDAO;
import com.fsoft.entity.Personal;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/person")
public class PersonServlet extends HttpServlet {
    private PersonalDAO dao = new PersonalDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Personal p = new Personal();
        p.setFirstName(req.getParameter("firstName"));
        p.setLastName(req.getParameter("lastName"));
        p.setTelephone(req.getParameter("telephone"));
        p.setEmail(req.getParameter("email"));
        p.setYouAreIn(req.getParameter("youAreIn"));
        p.setHobbies(req.getParameter("hobbies"));
        p.setDescription(req.getParameter("description"));

        dao.save(p);
        resp.sendRedirect("jsp/search.jsp");
    }
}