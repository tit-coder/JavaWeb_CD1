package com.fsoft.polls.servlet.admin;

import com.fsoft.polls.dao.PollDAO;
import com.fsoft.polls.model.Poll;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/edit")
public class EditPollServlet extends HttpServlet {
    private PollDAO pollDAO = new PollDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (req.getSession().getAttribute("admin") == null) {
            resp.sendRedirect(req.getContextPath() + "/admin/login");
            return;
        }
        int pollId = Integer.parseInt(req.getParameter("id"));
        Poll poll = pollDAO.getPollById(pollId);
        req.setAttribute("poll", poll);
        req.getRequestDispatcher("/views/admin/edit-poll.jsp").forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (req.getSession().getAttribute("admin") == null) {
            resp.sendRedirect(req.getContextPath() + "/admin/login");
            return;
        }
        int pollId = Integer.parseInt(req.getParameter("pollId"));
        String title = req.getParameter("title");
        String description = req.getParameter("description");
        int status = Integer.parseInt(req.getParameter("status"));

        Poll poll = new Poll(pollId, title, description, status);
        if (pollDAO.updatePoll(poll)) {
            resp.sendRedirect(req.getContextPath() + "/admin/polls?success=updated");
        } else {
            req.setAttribute("error", "Cập nhật thất bại!");
            req.getRequestDispatcher("/views/admin/edit-poll.jsp").forward(req, resp);
        }
    }
}