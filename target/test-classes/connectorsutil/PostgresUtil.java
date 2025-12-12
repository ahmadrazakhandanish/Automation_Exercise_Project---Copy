package utils;

import java.sql.*;

public class PostgresUtil {

    private static final String URL = "jdbc:postgresql://localhost:5432/dailydev";
    private static final String USER = "root";
    private static final String PASS = "toor";

    public static void initializeORSeedLoginData() {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {

            String createTableSQL = """
            CREATE TABLE IF NOT EXISTS login_data (
                id SERIAL PRIMARY KEY,
                email VARCHAR(100),
                password VARCHAR(100),
                expected BOOLEAN NOT NULL
            )
            """;
            try (Statement s = conn.createStatement()) {
                s.execute(createTableSQL);
            }

            String countSQL = "SELECT COUNT(*) FROM login_data";
            boolean isEmpty = false;
            try (Statement s = conn.createStatement(); ResultSet rs = s.executeQuery(countSQL)) {
                isEmpty = rs.next() && rs.getInt(1) == 0;
            }

            if (isEmpty) {
                String insertSQL = "INSERT INTO login_data (email, password, expected) VALUES (?, ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(insertSQL)) {
                    Object[][] data = {
                            {"ali982dsdlvj@email.com", "mbbxk5H45&|5", false},
                            {"wrongemail@gmail.sd;s809*fkj", "mbbxk5H45&|5", false}
                    };

                    for (Object[] row : data) {
                        ps.setString(1, (String) row[0]);
                        ps.setString(2, (String) row[1]);
                        ps.setBoolean(3, (Boolean) row[2]);
                        ps.addBatch();
                    }
                    ps.executeBatch();
                    System.out.println("[PostgresUtil] DB seeded with 2 login records.");
                }
            } else {
                System.out.println("[PostgresUtil] DB already seeded");
            }

        } catch (SQLException e) {
            System.out.println("[PostgresUtil] Issue Connecting DB: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static Object[][] getAllLoginData() throws SQLException {
        var list = new java.util.ArrayList<Object[]>();
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             Statement s = conn.createStatement();
             ResultSet rs = s.executeQuery("SELECT email, password, expected FROM login_data ORDER BY id")) {

            while (rs.next()) {
                list.add(new Object[]{
                        rs.getString("email"),
                        rs.getString("password"),
                        rs.getBoolean("expected")
                });
            }
        }
        return list.toArray(new Object[0][]);
    }

    public static void initializeORSeedSearchData() {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {

            String createTableSQL = """
            CREATE TABLE IF NOT EXISTS search_data (
                id SERIAL PRIMARY KEY,
                searchTerm VARCHAR(255),
                expected BOOLEAN NOT NULL
            )
            """;
            try (Statement s = conn.createStatement()) {
                s.execute(createTableSQL);
            }

            String countSQL = "SELECT COUNT(*) FROM search_data";
            boolean isEmpty = false;
            try (Statement s = conn.createStatement(); ResultSet rs = s.executeQuery(countSQL)) {
                isEmpty = rs.next() && rs.getInt(1) == 0;
            }

            if (isEmpty) {
                String insertSQL = "INSERT INTO search_data (searchTerm, expected) VALUES (?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(insertSQL)) {
                    Object[][] data = {
                            {"Programming Language", true},
                            {"Self Hosting", true}
                    };

                    for (Object[] row : data) {
                        ps.setString(1, (String) row[0]);
                        ps.setBoolean(2, (Boolean) row[1]);
                        ps.addBatch();
                    }
                    ps.executeBatch();
                    System.out.println("[PostgresUtil] DB seeded with 2 Search records.");
                }
            } else {
                System.out.println("[PostgresUtil] DB already seeded");
            }

        } catch (SQLException e) {
            System.out.println("[PostgresUtil] Issue Connecting DB: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static Object[][] getAllSearchData() throws SQLException {
        var list = new java.util.ArrayList<Object[]>();
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             Statement s = conn.createStatement();
             ResultSet rs = s.executeQuery("SELECT searchTerm, expected FROM search_data ORDER BY id")) {

            while (rs.next()) {
                list.add(new Object[]{
                        rs.getString("searchTerm"),
                        rs.getBoolean("expected")
                });
            }
        }
        return list.toArray(new Object[0][]);
    }
}
