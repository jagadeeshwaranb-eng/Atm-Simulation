import java.sql.*;

public class Database {

    private static final String URL = "jdbc:sqlite:database/atm.db";

    public static Connection connect() {
        try {
            return DriverManager.getConnection(URL);
        } catch (Exception e) {
            System.out.println("Database Error: " + e.getMessage());
            return null;
        }
    }

    public static void createTables() {
        String query = "CREATE TABLE IF NOT EXISTS accounts (" +
                       "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                       "name TEXT NOT NULL," +
                       "pin TEXT NOT NULL," +
                       "balance DOUBLE DEFAULT 0);";

        try (Connection conn = connect(); Statement stmt = conn.createStatement()) {
            stmt.execute(query);
        } catch (Exception e) {
            System.out.println("Table Creation Error: " + e.getMessage());
        }
    }
}
