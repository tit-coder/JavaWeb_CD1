package com.fsoft.polls.dao;

import com.fsoft.polls.model.Question;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuestionDAO {

    // Lấy danh sách question theo poll_id
    public List<Question> getQuestionsByPollId(int pollId) {
        List<Question> questions = new ArrayList<>();
        String sql = "SELECT q.* FROM question q " +
                     "JOIN poll_question pq ON q.question_id = pq.question_id " +
                     "WHERE pq.poll_id = ? ORDER BY q.question_id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, pollId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Question q = mapResultSetToQuestion(rs);
                q.setAnswers(new AnswerDAO().getAnswersByQuestionId(q.getQuestionId()));
                questions.add(q);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return questions;
    }

    // Thêm question mới và map với poll
    public boolean addQuestion(int pollId, Question question) {
        String sqlQuestion = "INSERT INTO question (content, is_multiple, is_required) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sqlQuestion, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, question.getContent());
            ps.setBoolean(2, question.isMultiple());
            ps.setBoolean(3, question.isRequired());

            if (ps.executeUpdate() > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    int questionId = rs.getInt(1);
                    // Map poll - question
                    return addPollQuestionMapping(pollId, questionId);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    private boolean addPollQuestionMapping(int pollId, int questionId) {
        String sql = "INSERT INTO poll_question (poll_id, question_id) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, pollId);
            ps.setInt(2, questionId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Xóa question (Ajax) - cascade sẽ xóa question_answer và poll_question
    public boolean deleteQuestion(int questionId) {
        String sql = "DELETE FROM question WHERE question_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, questionId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    private Question mapResultSetToQuestion(ResultSet rs) throws SQLException {
        Question q = new Question();
        q.setQuestionId(rs.getInt("question_id"));
        q.setContent(rs.getString("content"));
        q.setMultiple(rs.getBoolean("is_multiple"));
        q.setRequired(rs.getBoolean("is_required"));
        return q;
    }
}