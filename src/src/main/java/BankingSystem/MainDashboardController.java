
package BankingSystem;

import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class MainDashboardController {

    private final MainDashboardView view;
    private final Stage stage;

    public MainDashboardController(
            MainDashboardView view, Stage stage) {

        this.view = view;
        this.stage = stage;

        // Open Account button
        view.getOpenAccountButton().setOnAction(event ->
                openAccount());

        // Deposit button
        view.getDepositButton().setOnAction(event ->
                deposit());

        // Withdraw button
        view.getWithdrawButton().setOnAction(event ->
                withdraw());

        // View Transactions button
        view.getTransactionsButton().setOnAction(event ->
                viewTransactions());

        // Logout button
        view.getLogoutButton().setOnAction(event ->
                logout());
    }

    private void openAccount() {
        OpenAccountView accountView = new OpenAccountView();
        accountView.show(stage);

        new OpenAccountController(accountView, stage);
    }

    private void deposit() {
        DepositView depositView = new DepositView();
        depositView.show(stage);

        new DepositController(depositView, stage);
    }

    private void withdraw() {
        WithdrawView withdrawView = new WithdrawView();
        withdrawView.show(stage);

        new WithdrawController(withdrawView, stage);
    }


    private void viewTransactions() {
        TransactionView transactionView = new TransactionView();
        transactionView.show(stage);

        new TransactionController(transactionView, stage);
    }

    private void logout() {
        LogInView loginView = new LogInView();
        loginView.show(stage);

        new LogInController(loginView, stage);
    }

    private void showMessage(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}