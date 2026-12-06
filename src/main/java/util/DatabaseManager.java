package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DatabaseManager {

    private static final String DB_URL = "jdbc:sqlite::resource:countrydata.db";

    private static Connection connection;

    private DatabaseManager() {}

    public static synchronized Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(DB_URL);
            }
            return connection;
        } catch (SQLException e) {
            ErrorDialog.show("Failed to connect to database", e);
            throw new RuntimeException(e);
        }
    }

    public static synchronized void close() {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                ErrorDialog.show("Failed to close database connection", e);
            } finally {
                connection = null;
            }
        }
    }
}