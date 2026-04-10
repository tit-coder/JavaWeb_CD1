package com.fsoft.polls.servlet.admin;

import com.fsoft.polls.dao.AnswerDAO;
import com.fsoft.polls.dao.PollDAO;
import com.fsoft.polls.dao.QuestionDAO;
import com.fsoft.polls.model.Answer;
import com.fsoft.polls.model.Poll;
import com.fsoft.polls.model.Question;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/create")
public class CreatePollServlet extends HttpServlet {
    private PollDAO pollDAO = new PollDAO();
    private QuestionDAO questionDAO = new QuestionDAO();
    private AnswerDAO answerDAO = new AnswerDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        checkAdminLogin(req, resp);
        req.getRequestDispatcher("/views/admin/create-poll.jsp").forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        checkAdminLogin(req, resp);

        String title = req.getParameter("title");
        String description = req.getParameter("description");
        int status = Integer.parseInt(req.getParameter("status") != null ? req.getParameter("status") : "1");

        Poll poll = new Poll();
        poll.setTitle(title);
        poll.setDescription(description);
        poll.setStatus(status);

        if (pollDAO.createPoll(poll)) {
            // Xử lý dynamic questions
            int qIndex = 0;
            while (true) {
                String qContent = req.getParameter("question_" + qIndex);
                if (qContent == null || qContent.trim().isEmpty()) break;

                boolean isMultiple = "on".equals(req.getParameter("is_multiple_" + qIndex));
                boolean isRequired = "on".equals(req.getParameter("is_required_" + qIndex));

                Question question = new Question();
                question.setContent(qContent.trim());
                question.setMultiple(isMultiple);
                question.setRequired(isRequired);

                if (questionDAO.addQuestion(poll.getPollId(), question)) {
                    // Xử lý answers cho question này
                    int aIndex = 0;
                    while (true) {
                        String ansContent = req.getParameter("answer_" + qIndex + "_" + aIndex);
                        if (ansContent == null || ansContent.trim().isEmpty()) break;
                        Answer answer = new Answer();
                        answer.setContent(ansContent.trim());
                        answerDAO.addAnswer(question.getQuestionId(), answer);
                        aIndex++;
                    }
                }
                qIndex++;
            }
            resp.sendRedirect(req.getContextPath() + "/admin/polls?success=created");
        } else {
            req.setAttribute("error", "Không thể tạo poll!");
            req.getRequestDispatcher("/views/admin/create-poll.jsp").forward(req, resp);
        }
    }

    private void checkAdminLogin(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        if (req.getSession().getAttribute("admin") == null) {
            resp.sendRedirect(req.getContextPath() + "/admin/login");
        }
    }
}