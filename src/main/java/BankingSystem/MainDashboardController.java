package BankingSystem;

import java.sql.SQLException;
import java.util.List;
import javafx.stage.Stage;

public class MainDashboardController {

    private final MainDashboardView dashboardView;
    private final Stage stage;
    private final Customer customer;
    private final AccountDAO accountDAO = new AccountDAO();

    public MainDashboardController(
            MainDashboardView dashboardView,
            Stage stage,
            Customer customer) {

        this.dashboardView = dashboardView;
        this.stage = stage;
        this.customer = customer;

        // Connect the dashboard buttons
        dashboardView.getOpenAccountButton()
                .setOnAction(event -> openAccount());

        dashboardView.getDepositButton()
                .setOnAction(event -> deposit());

        dashboardView.getWithdrawButton()
                .setOnAction(event -> withdraw());

        dashboardView.getTransactionsButton()
                .setOnAction(event -> viewTransactions());

        dashboardView.getLogoutButton()
                .setOnAction(event -> logout());

        // Load the customer's saved accounts
        loadAccounts();
    }

    // Retrieve saved accounts from the database
    private void loadAccounts() {
        try {
            List<String> accounts =
                    accountDAO.getAccountsByCustomerId(
                            customer.getCustomerId());

            if (accounts.isEmpty()) {
                dashboardView.displayAccounts(
                        List.of("You have no accounts yet."));
            } else {
                dashboardView.displayAccounts(accounts);
            }

        } catch (SQLException e) {
            e.printStackTrace();

            dashboardView.displayAccounts(
                    List.of("Unable to load accounts. Please try again."));
        }
    }

    // Open Account screen
    private void openAccount() {
        OpenAccountView accountView = new OpenAccountView();
        accountView.show(stage);
        new OpenAccountController(accountView, stage, customer);
    }

    // Deposit screen
    private void deposit() {
        DepositView depositView = new DepositView();
        depositView.show(stage);
        new DepositController(depositView, stage, customer);
    }

    // Withdraw screen
    private void withdraw() {
        WithdrawView withdrawView = new WithdrawView();
        withdrawView.show(stage);
        new WithdrawController(withdrawView, stage, customer);
    }

    // Transaction history screen
    private void viewTransactions() {
        TransactionView transactionView = new TransactionView();
        transactionView.show(stage);
        new TransactionController(transactionView, stage, customer);
    }

    // Logout and return to login screen
    private void logout() {
        LogInView loginView = new LogInView();
        loginView.show(stage);
        new LogInController(loginView, stage);
    }
}