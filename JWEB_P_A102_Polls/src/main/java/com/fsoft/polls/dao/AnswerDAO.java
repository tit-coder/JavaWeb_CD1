package com.fsoft.polls.dao;

import com.fsoft.polls.model.Answer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnswerDAO {

    // Lấy answers theo question_id
    public List<Answer> getAnswersByQuestionId(int questionId) {
        List<Answer> answers = new ArrayList<>();
        String sql = "SELECT a.* FROM answer a " +
                     "JOIN question_answer qa ON a.answer_id = qa.answer_id " +
                     "WHERE qa.question_id = ? ORDER BY a.answer_id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, questionId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Answer answer = new Answer();
                answer.setAnswerId(rs.getInt("answer_id"));
                answer.setContent(rs.getString("content"));
                answers.add(answer);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return answers;
    }

    // Thêm answer mới và map với question
    public boolean addAnswer(int questionId, Answer answer) {
        String sqlAnswer = "INSERT INTO answer (content) VALUES (?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sqlAnswer, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, answer.getContent());

            if (ps.executeUpdate() > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    int answerId = rs.getInt(1);
                    return addQuestionAnswerMapping(questionId, answerId);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    private boolean addQuestionAnswerMapping(int questionId, int answerId) {
        String sql = "INSERT INTO question_answer (question_id, answer_id) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, questionId);
            ps.setInt(2, answerId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}