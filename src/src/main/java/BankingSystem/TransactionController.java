
package BankingSystem;

import javafx.collections.FXCollections;
import javafx.stage.Stage;

public class TransactionController {

    private final TransactionView view;
    private final Stage stage;

    public TransactionController(TransactionView view, Stage stage) {
        this.view = view;
        this.stage = stage;

        view.getBackButton().setOnAction(event -> backToDashboard());

        loadTransactions();
    }

    private void loadTransactions() {
        // Database connection is not implemented yet.
        view.setTransactions(FXCollections.observableArrayList());

        view.showMessage(
                "Transaction history will appear here once the database is connected.");
    }

    private void backToDashboard() {
        MainDashboardView dashboard = new MainDashboardView();
        dashboard.show(stage);

        new MainDashboardController(dashboard, stage);
    }
}
