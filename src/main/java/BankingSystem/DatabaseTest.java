
package BankingSystem;

import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseTest {

    public static void main(String[] args) {

        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            System.out.println(
                    "SUCCESS: Database connected!");

            System.out.println(
                    "Connection valid: "
                            + connection.isValid(2));

        } catch (SQLException e) {
            System.out.println(
                    "Database connection failed.");

            e.printStackTrace();
        }
    }
}
