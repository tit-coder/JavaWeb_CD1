package com.fsoft.polls.servlet.admin;

import com.fsoft.polls.dao.QuestionDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/delete-question")
public class DeleteQuestionServlet extends HttpServlet {
    private QuestionDAO questionDAO = new QuestionDAO();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (req.getSession().getAttribute("admin") == null) {
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            resp.getWriter().write("{\"success\": false}");
            return;
        }

        try {
            int questionId = Integer.parseInt(req.getParameter("questionId"));
            boolean success = questionDAO.deleteQuestion(questionId);
            resp.setContentType("application/json");
            resp.getWriter().write("{\"success\": " + success + "}");
        } catch (Exception e) {
            resp.getWriter().write("{\"success\": false}");
        }
    }
}
