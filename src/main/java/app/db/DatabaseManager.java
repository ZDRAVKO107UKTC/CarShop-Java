package app.db;

import java.sql.*;

public class DatabaseManager {
    private static final String DB_URL = "jdbc:sqlite:autoparts.db";

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    public static void createTables() {
        String sqlManufacturer = "CREATE TABLE IF NOT EXISTS manufacturers (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT, country TEXT, address TEXT, phone TEXT, fax TEXT)";

        String sqlPart = "CREATE TABLE IF NOT EXISTS parts (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT, code TEXT, category TEXT," +
                "buy_price REAL, sell_price REAL, manufacturer_id INTEGER," +
                "FOREIGN KEY(manufacturer_id) REFERENCES manufacturers(id))";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sqlManufacturer);
            stmt.execute(sqlPart);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
