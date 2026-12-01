
package BankingSystem;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.IOException;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:h2:./data/bankingdb";

    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static Connection getConnection()
            throws SQLException {

        try {
            Files.createDirectories(Path.of("data"));
        } catch (IOException e) {
            throw new SQLException(
                    "Could not create the database folder.", e);
        }

        return DriverManager.getConnection(
                URL, USER, PASSWORD);
    }
}

