package com.fsoft.polls.servlet;

import com.fsoft.polls.dao.PollDAO;
import com.fsoft.polls.model.Poll;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/polls")
public class PollListServlet extends HttpServlet {
    private PollDAO pollDAO = new PollDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Poll> polls = pollDAO.getActivePolls();
        req.setAttribute("polls", polls);
        req.getRequestDispatcher("/views/poll-list.jsp").forward(req, resp);
    }
}