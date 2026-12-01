
package BankingSystem;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AccountDAO {

    public int createAccount(
            long customerId,
            String accountType,
            double openingBalance,
            String branch) throws SQLException {

        if (customerId <= 0) {
            throw new IllegalArgumentException("Invalid customer.");
        }

        if (accountType == null ||
                !(accountType.equals("Savings")
                        || accountType.equals("Investment")
                        || accountType.equals("Cheque"))) {
            throw new IllegalArgumentException(
                    "Choose Savings, Investment, or Cheque.");
        }

        if (!Double.isFinite(openingBalance) || openingBalance < 0) {
            throw new IllegalArgumentException(
                    "Opening balance cannot be negative.");
        }

        if (branch == null || branch.isBlank()) {
            throw new IllegalArgumentException("Branch is required.");
        }

        try (Connection connection = DatabaseConnection.getConnection()) {

            String duplicateSql = """
                    SELECT 1
                    FROM accounts
                    WHERE customer_id = ?
                      AND account_type = ?
                    """;

            try (PreparedStatement statement =
                         connection.prepareStatement(duplicateSql)) {

                statement.setLong(1, customerId);
                statement.setString(2, accountType);

                try (ResultSet result = statement.executeQuery()) {
                    if (result.next()) {
                        throw new IllegalArgumentException(
                                "You already have a " + accountType
                                        + " Account. You can only have one account of each type.");
                    }
                }
            }

            try (Statement statement = connection.createStatement()) {
                statement.execute(
                        "CREATE SEQUENCE IF NOT EXISTS account_number_seq "
                                + "START WITH 10000001");
            }

            String customerSql = """
                    SELECT employed, company_name, company_address
                    FROM customers
                    WHERE customer_id = ?
                    """;

            try (PreparedStatement statement =
                         connection.prepareStatement(customerSql)) {

                statement.setLong(1, customerId);

                try (ResultSet result = statement.executeQuery()) {
                    if (!result.next()) {
                        throw new IllegalArgumentException(
                                "Customer does not exist.");
                    }

                    if (accountType.equals("Cheque")) {
                        boolean employed = result.getBoolean("employed");
                        String companyName =
                                result.getString("company_name");
                        String companyAddress =
                                result.getString("company_address");

                        if (!employed
                                || companyName == null
                                || companyName.isBlank()
                                || companyAddress == null
                                || companyAddress.isBlank()) {
                            throw new IllegalArgumentException(
                                    "Cheque Accounts require an employed "
                                            + "customer with company name and address.");
                        }
                    }
                }
            }

            int accountNumber;

            while (true) {
                try (Statement statement = connection.createStatement();
                     ResultSet result = statement.executeQuery(
                             "SELECT NEXT VALUE FOR account_number_seq")) {

                    result.next();
                    accountNumber = result.getInt(1);
                }

                if (!accountExists(accountNumber)) {
                    break;
                }
            }

            String insertSql = """
                    INSERT INTO accounts
                        (account_number, customer_id, account_type,
                         balance, branch)
                    VALUES (?, ?, ?, ?, ?)
                    """;

            try (PreparedStatement statement =
                         connection.prepareStatement(insertSql)) {

                statement.setInt(1, accountNumber);
                statement.setLong(2, customerId);
                statement.setString(3, accountType);
                statement.setBigDecimal(
                        4, BigDecimal.valueOf(openingBalance));
                statement.setString(5, branch);

                statement.executeUpdate();
            }

            return accountNumber;
        }
    }

    public boolean accountExists(int accountNumber)
            throws SQLException {

        String sql = """
                SELECT 1
                FROM accounts
                WHERE account_number = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, accountNumber);

            try (ResultSet result = statement.executeQuery()) {
                return result.next();
            }
        }
    }

    public List<String> getAccountsByCustomerId(long customerId)
            throws SQLException {

        List<String> accounts = new ArrayList<>();

        String sql = """
                SELECT account_number, account_type, balance, branch
                FROM accounts
                WHERE customer_id = ?
                ORDER BY account_number
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, customerId);

            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    int accountNumber =
                            result.getInt("account_number");
                    String accountType =
                            result.getString("account_type");
                    String balance =
                            result.getBigDecimal("balance").toPlainString();
                    String branch = result.getString("branch");

                    accounts.add(
                            "Account: " + accountNumber
                                    + " | Type: " + accountType
                                    + " | Balance: P" + balance
                                    + " | Branch: " + branch
                    );
                }
            }
        }

        return accounts;
    }

    // Deposit money and record the transaction together.
    public void depositToAccount(
            long customerId,
            int accountNumber,
            double amount) throws SQLException {

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                    "Deposit must be a positive amount.");
        }

        BigDecimal depositAmount = BigDecimal.valueOf(amount);

        String updateSql = """
                UPDATE accounts
                SET balance = balance + ?
                WHERE account_number = ?
                  AND customer_id = ?
                """;

        String transactionSql = """
                INSERT INTO transactions
                    (customer_id, account_number, transaction_type, amount)
                VALUES (?, ?, 'Deposit', ?)
                """;

        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);

            try {
                try (PreparedStatement statement =
                             connection.prepareStatement(updateSql)) {

                    statement.setBigDecimal(1, depositAmount);
                    statement.setInt(2, accountNumber);
                    statement.setLong(3, customerId);

                    int rowsUpdated = statement.executeUpdate();

                    if (rowsUpdated == 0) {
                        throw new IllegalArgumentException(
                                "Account not found or it does not belong to you.");
                    }
                }

                try (PreparedStatement statement =
                             connection.prepareStatement(transactionSql)) {

                    statement.setLong(1, customerId);
                    statement.setInt(2, accountNumber);
                    statement.setBigDecimal(3, depositAmount);

                    statement.executeUpdate();
                }

                connection.commit();

            } catch (SQLException | RuntimeException e) {
                connection.rollback();
                throw e;
            }
        }
    }

    // Withdraw money and record the transaction together.
    public void withdrawFromAccount(
            long customerId,
            int accountNumber,
            double amount) throws SQLException {

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                    "Withdrawal amount must be positive.");
        }

        BigDecimal withdrawalAmount = BigDecimal.valueOf(amount);

        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);

            try {
                String selectSql = """
                        SELECT balance
                        FROM accounts
                        WHERE account_number = ?
                          AND customer_id = ?
                        FOR UPDATE
                        """;

                BigDecimal currentBalance;

                try (PreparedStatement statement =
                             connection.prepareStatement(selectSql)) {

                    statement.setInt(1, accountNumber);
                    statement.setLong(2, customerId);

                    try (ResultSet result = statement.executeQuery()) {
                        if (!result.next()) {
                            throw new IllegalArgumentException(
                                    "Account not found or it does not belong to you.");
                        }

                        currentBalance = result.getBigDecimal("balance");
                    }
                }

                if (currentBalance.compareTo(withdrawalAmount) < 0) {
                    throw new IllegalArgumentException(
                            "Insufficient funds. Your balance is P"
                                    + currentBalance.toPlainString());
                }

                String updateSql = """
                        UPDATE accounts
                        SET balance = balance - ?
                        WHERE account_number = ?
                          AND customer_id = ?
                        """;

                try (PreparedStatement statement =
                             connection.prepareStatement(updateSql)) {

                    statement.setBigDecimal(1, withdrawalAmount);
                    statement.setInt(2, accountNumber);
                    statement.setLong(3, customerId);

                    int rowsUpdated = statement.executeUpdate();

                    if (rowsUpdated == 0) {
                        throw new IllegalArgumentException(
                                "Account not found or it does not belong to you.");
                    }
                }

                String transactionSql = """
                        INSERT INTO transactions
                            (customer_id, account_number,
                             transaction_type, amount)
                        VALUES (?, ?, 'Withdrawal', ?)
                        """;

                try (PreparedStatement statement =
                             connection.prepareStatement(transactionSql)) {

                    statement.setLong(1, customerId);
                    statement.setInt(2, accountNumber);
                    statement.setBigDecimal(3, withdrawalAmount);

                    statement.executeUpdate();
                }

                connection.commit();

            } catch (SQLException | RuntimeException e) {
                connection.rollback();
                throw e;
            }
        }
    }
}
