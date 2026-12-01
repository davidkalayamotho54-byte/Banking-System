package BankingSystem;

import javafx.stage.Stage;

public class DepositController {

    private final DepositView view;
    private final Stage stage;

    public DepositController(DepositView view, Stage stage) {
        this.view = view;
        this.stage = stage;

        view.getDepositButton().setOnAction(event -> deposit());
        view.getBackButton().setOnAction(event -> backToDashboard());
    }

    private void deposit() {
        String accountNumberText = view.getAccountNumber();
        String amountText = view.getAmount();

        if (accountNumberText.isEmpty() || amountText.isEmpty()) {
            view.showMessage("Please complete all fields.");
            return;
        }

        int accountNumber;

        try {
            accountNumber = Integer.parseInt(accountNumberText);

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
                view.showMessage("Deposit must be a positive amount.");
                return;
            }
        } catch (NumberFormatException e) {
            view.showMessage("Enter a valid deposit amount.");
            return;
        }

        Account account = BankingData.findAccount(accountNumber);

        if (account == null) {
            view.showMessage(
                    "Account not found. Please check the account number.");
            return;
        }

        try {
            account.deposit(amount);

            view.showMessage(
                    "Deposit successful! New balance: P"
                            + String.format("%.2f", account.getBalance()));

        } catch (IllegalArgumentException e) {
            view.showMessage(e.getMessage());
        }
    }

    private void backToDashboard() {
        MainDashboardView dashboard = new MainDashboardView();
        dashboard.show(stage);

        new MainDashboardController(dashboard, stage);
    }
}