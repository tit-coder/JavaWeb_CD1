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

@WebServlet(urlPatterns = {"/", "/home"})
public class HomeServlet extends HttpServlet {
    private PollDAO pollDAO = new PollDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Poll> activePolls = pollDAO.getActivePolls();
        request.setAttribute("activePolls", activePolls);
        request.getRequestDispatcher("/views/home.jsp").forward(request, response);
    }
}