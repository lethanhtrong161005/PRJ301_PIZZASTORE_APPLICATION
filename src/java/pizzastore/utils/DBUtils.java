package pizzastore.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DBUtils {

    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=PizzaStore";
    private static final String USER = "sa";
    private static final String PASSWORD = "12345";
    private static final Logger LOGGER = Logger.getLogger(DBUtils.class.getName());

    public static Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            connection = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            LOGGER.log(Level.SEVERE, "JDBC Driver not found", e);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "SQL Exception while connecting to DB", e);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Unexpected error during DB connection", e);
        } finally {
            if (connection == null) {
                LOGGER.log(Level.WARNING, "Database connection failed: Connection is null.");
            } else {
                LOGGER.log(Level.INFO, "Database connection created successfully.");
            }
        }
        return connection;
    }
    
}
