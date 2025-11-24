package com.vityarthi.terms;

import java.sql.*;

public class DBUtil {
    private static final String JDBC_URL = "jdbc:h2:./data/termsdb;AUTO_SERVER=TRUE";
    private static final String USER = "sa";
    private static final String PWD = "";
    static {
        try {
            Class.forName("org.h2.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, USER, PWD);
    }
    public static void initDatabase() {
        try (Connection c = getConnection()) {
            // run schema.sql from resources if available, else create tables programmatically
            try (Statement s = c.createStatement()) {
                s.execute("CREATE TABLE IF NOT EXISTS document (id INT AUTO_INCREMENT PRIMARY KEY, title VARCHAR(255), original_text CLOB, simplified_text CLOB, summary_text CLOB, uploaded_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, processed_at TIMESTAMP NULL, avg_risk_score DOUBLE);");
                s.execute("CREATE TABLE IF NOT EXISTS clause_flag (id INT AUTO_INCREMENT PRIMARY KEY, document_id INT, clause_text CLOB, clause_type VARCHAR(100), start_index INT, end_index INT, severity_score DOUBLE);");
            }
            System.out.println("Database initialized (H2) at ./data/termsdb.mv.db");
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
