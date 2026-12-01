
package BankingSystem;

import javafx.collections.FXCollections;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.util.List;

public class TransactionController {

    private final TransactionView view;
    private final Stage stage;
    private final Customer customer;

    public TransactionController(
            TransactionView view,
            Stage stage,
            Customer customer) {

        this.view = view;
        this.stage = stage;
        this.customer = customer;

        view.getBackButton()
                .setOnAction(event -> backToDashboard());

        loadTransactions();
    }

    private void loadTransactions() {
        try {
            TransactionDAO transactionDAO = new TransactionDAO();

            List<Transaction> transactions =
                    transactionDAO.getTransactionsByCustomerId(customer);

            view.setTransactions(
                    FXCollections.observableArrayList(transactions)
            );

            if (transactions.isEmpty()) {
                view.showMessage("No transactions found yet.");
            } else {
                view.showMessage("");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            view.showMessage(
                    "Could not load transaction history. Please try again."
            );
        }
    }

    private void backToDashboard() {
        MainDashboardView dashboard = new MainDashboardView();
        dashboard.show(stage);

        new MainDashboardController(dashboard, stage, customer);
    }
}
