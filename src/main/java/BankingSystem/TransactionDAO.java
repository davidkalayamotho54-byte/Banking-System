
package BankingSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    public List<Transaction> getTransactionsByCustomerId(
            Customer customer) throws SQLException {

        if (customer == null) {
            throw new IllegalArgumentException(
                    "Customer cannot be null.");
        }

        List<Transaction> transactions = new ArrayList<>();

        String sql = """
                SELECT
                    t.transaction_id,
                    t.transaction_type,
                    t.amount,
                    t.transaction_date,
                    a.account_number,
                    a.balance,
                    a.branch
                FROM transactions t
                INNER JOIN accounts a
                    ON t.account_number = a.account_number
                WHERE t.customer_id = ?
                ORDER BY t.transaction_date DESC,
                         t.transaction_id DESC
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setLong(1, customer.getCustomerId());

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    int transactionId =
                            result.getInt("transaction_id");

                    String transactionType =
                            result.getString("transaction_type");

                    double amount =
                            result.getBigDecimal("amount")
                                    .doubleValue();

                    int accountNumber =
                            result.getInt("account_number");

                    double balance =
                            result.getBigDecimal("balance")
                                    .doubleValue();

                    String branch =
                            result.getString("branch");

                    Timestamp timestamp =
                            result.getTimestamp("transaction_date");

                    LocalDateTime transactionDate =
                            timestamp.toLocalDateTime();

                    Account account = new Account(
                            accountNumber,
                            balance,
                            branch,
                            customer
                    );

                    Transaction transaction = new Transaction(
                            transactionId,
                            transactionType,
                            amount,
                            account,
                            transactionDate
                    );

                    transactions.add(transaction);
                }
            }
        }

        return transactions;
    }
}

