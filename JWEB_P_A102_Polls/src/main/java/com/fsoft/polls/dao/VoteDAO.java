package com.fsoft.polls.dao;

import java.sql.*;

public class VoteDAO {

    // Kiểm tra user (theo IP) đã vote cho answer này chưa
    public boolean hasVoted(String ipAddress, int answerId) {
        String sql = "SELECT COUNT(*) FROM answer_user au " +
                     "JOIN user_voter uv ON au.user_id = uv.user_id " +
                     "WHERE uv.ip_address = ? AND au.answer_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ipAddress);
            ps.setInt(2, answerId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Ghi nhận vote: tạo user_voter (nếu chưa có) và insert vào answer_user
    public boolean recordVote(int answerId, String ipAddress) {
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false); // Transaction

            // Kiểm tra hoặc tạo user_voter
            int userId = getOrCreateUserVoter(conn, ipAddress);

            // Ghi vote
            String sql = "INSERT INTO answer_user (answer_id, user_id) VALUES (?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, answerId);
                ps.setInt(2, userId);
                int result = ps.executeUpdate();

                conn.commit();
                return result > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    private int getOrCreateUserVoter(Connection conn, String ipAddress) throws SQLException {
        String selectSql = "SELECT user_id FROM user_voter WHERE ip_address = ?";
        try (PreparedStatement ps = conn.prepareStatement(selectSql)) {
            ps.setString(1, ipAddress);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("user_id");
            }
        }

        // Tạo mới
        String insertSql = "INSERT INTO user_voter (ip_address) VALUES (?)";
        try (PreparedStatement ps = conn.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, ipAddress);
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        throw new SQLException("Cannot create user_voter");
    }

    // (Tùy chọn) Lấy kết quả vote theo poll (số lượng vote mỗi answer)
    public int getVoteCountForAnswer(int answerId) {
        String sql = "SELECT COUNT(*) FROM answer_user WHERE answer_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, answerId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}