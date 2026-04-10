package com.fsoft.cms;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() throws Exception {
        // Driver cho MySQL 8.0
        Class.forName("com.mysql.cj.jdbc.Driver");
        String url = "jdbc:mysql://localhost:3306/cms_db?useSSL=false&serverTimezone=UTC";
        return DriverManager.getConnection(url, "root", "123456"); // Thay pass của bạn vào đây
    }
}