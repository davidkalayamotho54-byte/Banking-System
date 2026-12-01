
package BankingSystem;

import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class CustomerDAO {

    private static final int ITERATIONS = 210000;
    private static final int KEY_LENGTH = 256;

    private static String hashPassword(String password) {
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);

        PBEKeySpec spec = new PBEKeySpec(
                password.toCharArray(),
                salt,
                ITERATIONS,
                KEY_LENGTH
        );

        try {
            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance(
                            "PBKDF2WithHmacSHA256");

            byte[] hash = factory.generateSecret(spec).getEncoded();

            return ITERATIONS + ":"
                    + Base64.getEncoder().encodeToString(salt) + ":"
                    + Base64.getEncoder().encodeToString(hash);

        } catch (Exception e) {
            throw new IllegalStateException(
                    "Could not secure the password.", e);
        } finally {
            spec.clearPassword();
        }
    }

    private static boolean verifyPassword(
            String password, String storedHash) {

        if (password == null || storedHash == null) {
            return false;
        }

        String[] parts = storedHash.split(":");

        if (parts.length != 3) {
            return false;
        }

        try {
            int iterations = Integer.parseInt(parts[0]);
            byte[] salt = Base64.getDecoder().decode(parts[1]);
            byte[] expectedHash =
                    Base64.getDecoder().decode(parts[2]);

            PBEKeySpec spec = new PBEKeySpec(
                    password.toCharArray(),
                    salt,
                    iterations,
                    expectedHash.length * 8
            );

            try {
                SecretKeyFactory factory =
                        SecretKeyFactory.getInstance(
                                "PBKDF2WithHmacSHA256");

                byte[] actualHash =
                        factory.generateSecret(spec).getEncoded();

                return java.security.MessageDigest.isEqual(
                        expectedHash, actualHash);
            } finally {
                spec.clearPassword();
            }

        } catch (Exception e) {
            return false;
        }
    }

    public boolean registerCustomer(
            String firstName,
            String address,
            String phone,
            String email,
            String username,
            String password,
            boolean employed,
            String companyName,
            String companyAddress) throws SQLException {

        String sql = """
            INSERT INTO customers
                (first_name, address, phone, email,
                 username, password_hash, employed,
                 company_name, company_address)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        String passwordHash = hashPassword(password);

        try (Connection connection =
                     DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, firstName);
            statement.setString(2, address);
            statement.setString(3, phone);
            statement.setString(4, email);
            statement.setString(5, username);
            statement.setString(6, passwordHash);
            statement.setBoolean(7, employed);
            statement.setString(8, companyName);
            statement.setString(9, companyAddress);

            return statement.executeUpdate() == 1;
        }
    }

    public boolean authenticate(
            String username, String password)
            throws SQLException {

        String sql = """
            SELECT password_hash
            FROM customers
            WHERE username = ?
            """;

        try (Connection connection =
                     DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, username);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return verifyPassword(
                            password,
                            result.getString("password_hash"));
                }
                return false;
            }
        }
    }

    public Customer findByUsername(String username)
            throws SQLException {

        String sql = """
            SELECT customer_id, first_name, address, phone, email,
                   employed, company_name, company_address
            FROM customers
            WHERE username = ?
            """;

        try (Connection connection =
                     DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, username);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return new Customer(
                            result.getLong("customer_id"),
                            result.getString("first_name"),
                            result.getString("address"),
                            result.getString("phone"),
                            result.getString("email"),
                            result.getBoolean("employed"),
                            result.getString("company_name"),
                            result.getString("company_address")
                    );
                }
                return null;
            }
        }
    }
}
