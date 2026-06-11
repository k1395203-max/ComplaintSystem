package com.project.dao;
import java.sql.*;

public class DBConnection {
    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/complaint_system?useSSL=false&allowPublicKeyRetrieval=true",
            "root",
            "kruthi123"
        );
    }
}