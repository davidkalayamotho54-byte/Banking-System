
package BankingSystem;

import javafx.stage.Stage;

public class WithdrawController {

    private final WithdrawView view;
    private final Stage stage;

    public WithdrawController(WithdrawView view, Stage stage) {
        this.view = view;
        this.stage = stage;

        view.getWithdrawButton().setOnAction(event -> withdraw());
        view.getBackButton().setOnAction(event -> backToDashboard());
    }

    private void withdraw() {
        String accountNumber = view.getAccountNumber();
        String amountText = view.getAmount();

        if (accountNumber.isEmpty() || amountText.isEmpty()) {
            view.showMessage("Please complete all fields.");
            return;
        }

        try {
            int number = Integer.parseInt(accountNumber);

            if (number <= 0) {
                view.showMessage("Account number must be positive.");
                return;
            }
        } catch (NumberFormatException e) {
            view.showMessage("Enter a valid account number.");
            return;
        }

        try {
            double amount = Double.parseDouble(amountText);

            if (!Double.isFinite(amount) || amount <= 0) {
                view.showMessage(
                        "Withdrawal amount must be positive.");
                return;
            }

            view.showMessage(
                    "Details validated. Database withdrawal is not connected yet; "
                            + "no money has been withdrawn.");

        } catch (NumberFormatException e) {
            view.showMessage("Enter a valid withdrawal amount.");
        }
    }

    private void backToDashboard() {
        MainDashboardView dashboard = new MainDashboardView();
        dashboard.show(stage);

        new MainDashboardController(dashboard, stage);
    }
}
