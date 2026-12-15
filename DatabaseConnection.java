
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;

public class DatabaseConnection {

    public static Connection getConnection() throws SQLException {

        Properties properties = new Properties();

        // Read database credentials from db.properties
        try (FileInputStream file = new FileInputStream("db.properties")) {
            properties.load(file);
        } catch (IOException e) {
            throw new SQLException("Database configuration file not found!", e);
        }

        String url = properties.getProperty("db.url")
                + "SmartPlacementHub";

        String username = properties.getProperty("db.username");
        String password = properties.getProperty("db.password");

        if (username == null || password == null) {
            throw new SQLException("Database credentials are missing!");
        }

        // Establish database connection
        return DriverManager.getConnection(url, username, password);
    }
}
