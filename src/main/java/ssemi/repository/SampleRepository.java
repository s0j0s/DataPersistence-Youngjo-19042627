package ssemi.repository;

import ssemi.db.DatabaseManager;
import ssemi.model.Sample;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SampleRepository {

    // CREATE
    public void save(Sample sample) {
        String sql = "INSERT INTO SAMPLE (SAMPLE_ID, NAME, SPEC, STOCK) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, sample.getSampleId());
            ps.setString(2, sample.getName());
            ps.setString(3, sample.getSpec());
            ps.setInt(4, sample.getStock());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("저장 실패: " + e.getMessage(), e);
        }
    }

    // READ ALL
    public List<Sample> findAll() {
        String sql = "SELECT * FROM SAMPLE ORDER BY SAMPLE_ID";
        List<Sample> result = new ArrayList<>();
        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                result.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("조회 실패: " + e.getMessage(), e);
        }
        return result;
    }

    // READ ONE
    public Optional<Sample> findById(String sampleId) {
        String sql = "SELECT * FROM SAMPLE WHERE SAMPLE_ID = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, sampleId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(mapRow(rs));

        } catch (SQLException e) {
            throw new RuntimeException("조회 실패: " + e.getMessage(), e);
        }
        return Optional.empty();
    }

    // UPDATE
    public boolean update(String sampleId, int newStock) {
        String sql = "UPDATE SAMPLE SET STOCK = ? WHERE SAMPLE_ID = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, newStock);
            ps.setString(2, sampleId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("수정 실패: " + e.getMessage(), e);
        }
    }

    // DELETE
    public boolean delete(String sampleId) {
        String sql = "DELETE FROM SAMPLE WHERE SAMPLE_ID = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, sampleId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("삭제 실패: " + e.getMessage(), e);
        }
    }

    private Sample mapRow(ResultSet rs) throws SQLException {
        return new Sample(
                rs.getString("SAMPLE_ID"),
                rs.getString("NAME"),
                rs.getString("SPEC"),
                rs.getInt("STOCK")
        );
    }
}
