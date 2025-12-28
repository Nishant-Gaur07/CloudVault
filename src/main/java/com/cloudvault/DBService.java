package com.cloudvault;

import java.sql.*;

public class DBService {

    private final Connection conn;

    public DBService(String url, String user, String password) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver"); // IMPORTANT
        this.conn = DriverManager.getConnection(url, user, password);
    }

    public void createTable() throws SQLException {
        String sql = """
            CREATE TABLE IF NOT EXISTS files (
                id INT AUTO_INCREMENT PRIMARY KEY,
                filename VARCHAR(255) NOT NULL,
                s3key VARCHAR(255) NOT NULL
            )
        """;
        try (Statement st = conn.createStatement()) {
            st.execute(sql);
        }
    }

    public void insertFile(String filename, String s3key) throws SQLException {
        String sql = "INSERT INTO files (filename, s3key) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, filename);
            ps.setString(2, s3key);
            ps.executeUpdate();
        }
    }

    public String getS3Key(String filename) throws SQLException {
        String sql = "SELECT s3key FROM files WHERE filename=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, filename);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getString("s3key") : null;
        }
    }

    public void deleteFile(String filename) throws SQLException {
        String sql = "DELETE FROM files WHERE filename=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, filename);
            ps.executeUpdate();
        }
    }
}
