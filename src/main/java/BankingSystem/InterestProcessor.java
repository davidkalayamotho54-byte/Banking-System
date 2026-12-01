
package BankingSystem;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

public class InterestProcessor {

    private record AccountRow(
            int accountNumber,
            long customerId,
            String accountType,
            BigDecimal balance) {
    }

    public void processMonthlyInterest() throws SQLException {

        String interestMonth = YearMonth.now().toString();

        String selectSql = """
                SELECT account_number, customer_id,
                       account_type, balance
                FROM accounts
                WHERE account_type IN ('Savings', 'Investment')
                ORDER BY account_number
                """;

        String checkSql = """
                SELECT 1
                FROM interest_payments
                WHERE account_number = ?
                  AND interest_month = ?
                """;

        String updateSql = """
                UPDATE accounts
                SET balance = balance + ?
                WHERE account_number = ?
                """;

        String transactionSql = """
                INSERT INTO transactions
                    (customer_id, account_number,
                     transaction_type, amount)
                VALUES (?, ?, 'Interest', ?)
                """;

        String paymentSql = """
                INSERT INTO interest_payments
                    (account_number, interest_month, interest_amount)
                VALUES (?, ?, ?)
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {
                List<AccountRow> accounts = new ArrayList<>();

                try (PreparedStatement statement =
                             connection.prepareStatement(selectSql);
                     ResultSet result = statement.executeQuery()) {

                    while (result.next()) {
                        accounts.add(new AccountRow(
                                result.getInt("account_number"),
                                result.getLong("customer_id"),
                                result.getString("account_type"),
                                result.getBigDecimal("balance")
                        ));
                    }
                }

                for (AccountRow account : accounts) {

                    // Skip accounts already processed this month.
                    try (PreparedStatement statement =
                                 connection.prepareStatement(checkSql)) {

                        statement.setInt(1, account.accountNumber());
                        statement.setString(2, interestMonth);

                        try (ResultSet result = statement.executeQuery()) {
                            if (result.next()) {
                                continue;
                            }
                        }
                    }

                    BigDecimal rate;

                    if ("Savings".equals(account.accountType())) {
                        rate = new BigDecimal("0.0005");
                    } else {
                        rate = new BigDecimal("0.05");
                    }

                    BigDecimal interest = account.balance()
                            .multiply(rate)
                            .setScale(2, RoundingMode.HALF_UP);

                    if (interest.compareTo(BigDecimal.ZERO) <= 0) {
                        continue;
                    }

                    // Update the account balance.
                    try (PreparedStatement statement =
                                 connection.prepareStatement(updateSql)) {

                        statement.setBigDecimal(1, interest);
                        statement.setInt(2, account.accountNumber());

                        if (statement.executeUpdate() != 1) {
                            throw new SQLException(
                                    "Could not update account "
                                            + account.accountNumber());
                        }
                    }

                    // Record the interest in transaction history.
                    try (PreparedStatement statement =
                                 connection.prepareStatement(transactionSql)) {

                        statement.setLong(1, account.customerId());
                        statement.setInt(2, account.accountNumber());
                        statement.setBigDecimal(3, interest);
                        statement.executeUpdate();
                    }

                    // Record that this account was processed this month.
                    try (PreparedStatement statement =
                                 connection.prepareStatement(paymentSql)) {

                        statement.setInt(1, account.accountNumber());
                        statement.setString(2, interestMonth);
                        statement.setBigDecimal(3, interest);
                        statement.executeUpdate();
                    }
                }

                connection.commit();

            } catch (SQLException | RuntimeException e) {
                connection.rollback();
                throw e;
            }
        }
    }
}
