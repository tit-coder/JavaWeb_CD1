package com.fsoft.polls.servlet.admin;
import com.fsoft.polls.dao.PollDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/delete")
public class DeletePollServlet extends HttpServlet {

    private PollDAO pollDAO = new PollDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        if (req.getSession().getAttribute("admin") == null) {
            resp.sendRedirect(req.getContextPath() + "/admin/login");
            return;
        }

        int pollId = Integer.parseInt(req.getParameter("id"));
        if (pollDAO.deletePoll(pollId)) {
            resp.sendRedirect(req.getContextPath() + "/admin/polls?success=deleted");
        } else {
            resp.sendRedirect(req.getContextPath() + "/admin/polls?error=delete_failed");
        }
    }
}