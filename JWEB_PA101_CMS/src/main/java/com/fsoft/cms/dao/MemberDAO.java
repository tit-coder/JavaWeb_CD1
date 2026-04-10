package com.fsoft.cms.dao;

import com.fsoft.cms.DBConnection;
import com.fsoft.cms.model.Member;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MemberDAO {
    public boolean registerMember(Member member) throws Exception {
        String sql = "INSERT INTO Member (Username, Email, Password) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, member.getUsername());
            ps.setString(2, member.getEmail());
            ps.setString(3, member.getPassword());
            return ps.executeUpdate() > 0;
        }
    }

    public Member login(String email, String password) throws Exception {
        String sql = "SELECT * FROM Member WHERE Email = ? AND Password = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Member m = new Member();
                m.setId(rs.getInt("id"));
                m.setEmail(rs.getString("Email"));
                return m;
            }
        }
        return null;
    }

    public boolean updateMember(Member member) throws Exception {
        String sql = "UPDATE Member SET Firstname=?, Lastname=?, Phone=?, Description=?, UpdateTime=NOW() WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, member.getFirstname());
            ps.setString(2, member.getLastname());
            ps.setString(3, member.getPhone());
            ps.setString(4, member.getDescription());
            ps.setInt(5, member.getId());

            return ps.executeUpdate() > 0;
        }
    }
}