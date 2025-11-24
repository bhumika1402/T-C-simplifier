package com.vityarthi.terms.dao;

import com.vityarthi.terms.model.Document;
import com.vityarthi.terms.DBUtil;

import java.sql.*;

public class DocumentDAO {

    public long insert(Document d) throws SQLException {
        String sql = "INSERT INTO document(title, original_text) VALUES(?, ?)";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, d.getTitle());
            ps.setClob(2, new java.io.StringReader(d.getOriginalText()));
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getLong(1);
            }
        }
        return -1;
    }

    public void updateProcessed(Document d) throws SQLException {
        String sql = "UPDATE document SET simplified_text = ?, summary_text = ?, processed_at = CURRENT_TIMESTAMP, avg_risk_score = ? WHERE id = ?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setClob(1, new java.io.StringReader(d.getSimplifiedText()));
            ps.setClob(2, new java.io.StringReader(d.getSummaryText()));
            ps.setObject(3, d.getAvgRiskScore());
            ps.setLong(4, d.getId());
            ps.executeUpdate();
        }
    }

    public Document findById(long id) throws SQLException {
        String sql = "SELECT id, title, original_text, simplified_text, summary_text, avg_risk_score FROM document WHERE id = ?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Document d = new Document();
                    d.setId(rs.getLong("id"));
                    d.setTitle(rs.getString("title"));
                    d.setOriginalText(readClob(rs.getClob("original_text")));
                    d.setSimplifiedText(readClob(rs.getClob("simplified_text")));
                    d.setSummaryText(readClob(rs.getClob("summary_text")));
                    d.setAvgRiskScore(rs.getDouble("avg_risk_score"));
                    return d;
                }
            }
        }
        return null;
    }

    private String readClob(Clob c) throws SQLException {
        if (c == null) return "";
        try (java.io.Reader r = c.getCharacterStream()) {
            StringBuilder sb = new StringBuilder();
            char[] buf = new char[2048];
            int n;
            while ((n = r.read(buf)) != -1) sb.append(buf, 0, n);
            return sb.toString();
        } catch (Exception e) {
            throw new SQLException(e);
        }
    }
}
