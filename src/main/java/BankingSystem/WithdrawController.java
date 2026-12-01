package BankingSystem;

import javafx.stage.Stage;
import java.sql.SQLException;

public class WithdrawController {

    private final WithdrawView view;
    private final Stage stage;
    private final Customer customer;
    private final AccountDAO accountDAO = new AccountDAO();

    public WithdrawController(
            WithdrawView view,
            Stage stage,
            Customer customer) {

        this.view = view;
        this.stage = stage;
        this.customer = customer;

        view.getWithdrawButton().setOnAction(event -> withdraw());
        view.getBackButton().setOnAction(event -> backToDashboard());
    }

    private void withdraw() {
        String accountText = view.getAccountNumber().trim();
        String amountText = view.getAmount().trim();

        if (accountText.isEmpty() || amountText.isEmpty()) {
            view.showMessage("Please complete all fields.");
            return;
        }

        int accountNumber;

        try {
            accountNumber = Integer.parseInt(accountText);

            if (accountNumber <= 0) {
                view.showMessage("Account number must be positive.");
                return;
            }
        } catch (NumberFormatException e) {
            view.showMessage("Enter a valid account number.");
            return;
        }

        double amount;

        try {
            amount = Double.parseDouble(amountText);

            if (!Double.isFinite(amount) || amount <= 0) {
                view.showMessage(
                        "Withdrawal amount must be positive.");
                return;
            }
        } catch (NumberFormatException e) {
            view.showMessage("Enter a valid withdrawal amount.");
            return;
        }

        try {
            accountDAO.withdrawFromAccount(
                    customer.getCustomerId(),
                    accountNumber,
                    amount);

            view.showMessage(
                    "Withdrawal successful! Amount withdrawn: P"
                            + String.format("%.2f", amount)
                            + ". Return to the dashboard to see your updated balance.");

        } catch (IllegalArgumentException e) {
            view.showMessage(e.getMessage());

        } catch (SQLException e) {
            e.printStackTrace();
            view.showMessage(
                    "The withdrawal could not be completed. Please try again.");
        }
    }

    private void backToDashboard() {
        MainDashboardView dashboard = new MainDashboardView();
        dashboard.show(stage);
        new MainDashboardController(dashboard, stage, customer);
    }
}