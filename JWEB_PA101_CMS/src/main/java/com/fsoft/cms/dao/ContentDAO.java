package com.fsoft.cms.dao;
import com.fsoft.cms.model.Content;
import com.fsoft.cms.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContentDAO {
    public List<Content> getAllContent() throws Exception {
        List<Content> list = new ArrayList<>();
        String sql = "SELECT * FROM Content ORDER BY CreatedDate DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Content c = new Content();
                c.setId(rs.getInt("id"));
                c.setTitle(rs.getString("Title"));
                c.setBrief(rs.getString("Brief"));
                c.setContent(rs.getString("Content"));
                c.setCreatedDate(rs.getString("CreatedDate"));
                list.add(c);
            }
        }
        return list;
    }

    public boolean addContent(Content c) throws Exception {
        String sql = "INSERT INTO Content (Title, Brief, Content, AuthorId) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getTitle());
            ps.setString(2, c.getBrief());
            ps.setString(3, c.getContent());
            ps.setInt(4, c.getAuthorId());
            return ps.executeUpdate() > 0;
        }
    }
}