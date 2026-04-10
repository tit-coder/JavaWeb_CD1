package com.fsoft.polls.servlet;

import com.fsoft.polls.dao.VoteDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/vote")
public class VoteServlet extends HttpServlet {
    private VoteDAO voteDAO = new VoteDAO();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pollIdStr = req.getParameter("pollId");
        String[] answerIds = req.getParameterValues("answerIds");

        if (pollIdStr == null || answerIds == null || answerIds.length == 0) {
            resp.sendRedirect(req.getContextPath() + "/poll-detail?id=" + pollIdStr + "&error=no_selection");
            return;
        }

        int pollId = Integer.parseInt(pollIdStr);
        String ip = req.getRemoteAddr();

        boolean alreadyVoted = false;
        for (String ansStr : answerIds) {
            int answerId = Integer.parseInt(ansStr);
            if (voteDAO.hasVoted(ip, answerId)) {
                alreadyVoted = true;
                break;
            }
            voteDAO.recordVote(answerId, ip);
        }

        if (alreadyVoted) {
            resp.sendRedirect(req.getContextPath() + "/poll-detail?id=" + pollId + "&error=already_voted");
        } else {
            resp.sendRedirect(req.getContextPath() + "/poll-detail?id=" + pollId + "&success=voted");
        }
    }
}