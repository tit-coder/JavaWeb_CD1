package com.fsoft.polls.dao;

import com.fsoft.polls.model.Poll;
import com.fsoft.polls.model.Question;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PollDAO {

    // Lấy tất cả poll (dùng cho admin)
    public List<Poll> getAllPolls() {
        List<Poll> polls = new ArrayList<>();
        String sql = "SELECT * FROM poll ORDER BY created_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Poll poll = mapResultSetToPoll(rs);
                poll.setQuestions(getQuestionsByPollId(poll.getPollId())); // Load questions
                polls.add(poll);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return polls;
    }

    // Lấy poll đang active (dùng cho public)
    public List<Poll> getActivePolls() {
        List<Poll> polls = new ArrayList<>();
        String sql = "SELECT * FROM poll WHERE status = 1 ORDER BY created_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Poll poll = mapResultSetToPoll(rs);
                polls.add(poll);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return polls;
    }

    // Lấy poll theo ID (chi tiết để vote)
    public Poll getPollById(int pollId) {
        String sql = "SELECT * FROM poll WHERE poll_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, pollId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Poll poll = mapResultSetToPoll(rs);
                poll.setQuestions(getQuestionsByPollId(pollId));
                return poll;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // Tạo poll mới
    public boolean createPoll(Poll poll) {
        String sql = "INSERT INTO poll (title, description, status) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, poll.getTitle());
            ps.setString(2, poll.getDescription());
            ps.setInt(3, poll.getStatus());

            int affectedRows = ps.executeUpdate();
            if (affectedRows > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    poll.setPollId(rs.getInt(1));
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Cập nhật poll
    public boolean updatePoll(Poll poll) {
        String sql = "UPDATE poll SET title=?, description=?, status=? WHERE poll_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, poll.getTitle());
            ps.setString(2, poll.getDescription());
            ps.setInt(3, poll.getStatus());
            ps.setInt(4, poll.getPollId());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Xóa poll (cascade sẽ xóa poll_question)
    public boolean deletePoll(int pollId) {
        String sql = "DELETE FROM poll WHERE poll_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, pollId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Helper method
    private Poll mapResultSetToPoll(ResultSet rs) throws SQLException {
        Poll poll = new Poll();
        poll.setPollId(rs.getInt("poll_id"));
        poll.setTitle(rs.getString("title"));
        poll.setDescription(rs.getString("description"));
        poll.setStatus(rs.getInt("status"));
        poll.setCreatedDate(rs.getTimestamp("created_date"));
        return poll;
    }

    // Lấy questions của một poll (sẽ gọi từ QuestionDAO hoặc ở đây)
    private List<Question> getQuestionsByPollId(int pollId) {
        return new QuestionDAO().getQuestionsByPollId(pollId);
    }
}