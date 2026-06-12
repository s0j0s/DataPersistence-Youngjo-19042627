package ssemi.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {

    // 파일 기반 H2 — ./data/ssemi.mv.db 에 저장, 재실행 후에도 유지
    private static final String URL = "jdbc:h2:./data/ssemi";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void initialize() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS SAMPLE (
                    SAMPLE_ID   VARCHAR(20)  PRIMARY KEY,
                    NAME        VARCHAR(100) NOT NULL,
                    SPEC        VARCHAR(200) NOT NULL,
                    STOCK       INT          NOT NULL DEFAULT 0
                )
            """);

            System.out.println("[DB] 초기화 완료 — jdbc:h2:./data/ssemi");

        } catch (SQLException e) {
            throw new RuntimeException("DB 초기화 실패: " + e.getMessage(), e);
        }
    }
}
