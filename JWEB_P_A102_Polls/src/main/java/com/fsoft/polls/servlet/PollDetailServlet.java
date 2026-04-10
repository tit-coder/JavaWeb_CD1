package com.fsoft.polls.servlet;

import com.fsoft.polls.dao.PollDAO;
import com.fsoft.polls.model.Poll;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/poll-detail")
public class PollDetailServlet extends HttpServlet {
    private PollDAO pollDAO = new PollDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            int pollId = Integer.parseInt(req.getParameter("id"));
            Poll poll = pollDAO.getPollById(pollId);
            if (poll == null) {
                resp.sendRedirect(req.getContextPath() + "/polls?error=not_found");
                return;
            }
            req.setAttribute("poll", poll);
            req.getRequestDispatcher("/views/poll-detail.jsp").forward(req, resp);
        } catch (Exception e) {
            resp.sendRedirect(req.getContextPath() + "/polls?error=invalid_id");
        }
    }
}