package com.fsoft.polls.servlet.admin;

import com.fsoft.polls.dao.PollDAO;
import com.fsoft.polls.model.Poll;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/polls")
public class AdminPollListServlet extends HttpServlet {
    private PollDAO pollDAO = new PollDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (request.getSession().getAttribute("admin") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/login");
            return;
        }
        List<Poll> polls = pollDAO.getAllPolls();
        request.setAttribute("polls", polls);
        request.getRequestDispatcher("/views/admin/poll-list.jsp").forward(request, response);
    }
}