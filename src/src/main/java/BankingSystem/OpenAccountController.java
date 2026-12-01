
package BankingSystem;

import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class OpenAccountController {

    private final OpenAccountView view;
    private final Stage stage;

    public OpenAccountController(OpenAccountView view, Stage stage) {
        this.view = view;
        this.stage = stage;

        view.getOpenButton().setOnAction(event -> openAccount());

        view.getBackButton().setOnAction(event -> backToDashboard());
    }

    private void openAccount() {
        String customerIdText = view.getCustomerId();
        String accountType = view.getAccountType();
        String depositText = view.getDeposit();

        // Check that all fields have been completed.
        if (customerIdText.isEmpty()
                || accountType == null
                || depositText.isEmpty()) {

            view.showMessage("Please complete all fields.");
            return;
        }

        int customerId;
        double deposit;

        // Validate the customer ID.
        try {
            customerId = Integer.parseInt(customerIdText);

            if (customerId <= 0) {
                view.showMessage("Customer ID must be positive.");
                return;
            }
        } catch (NumberFormatException e) {
            view.showMessage("Customer ID must be a whole number.");
            return;
        }

        // Validate the opening deposit.
        try {
            deposit = Double.parseDouble(depositText);

            if (!Double.isFinite(deposit) || deposit <= 0) {
                view.showMessage(
                        "Opening deposit must be a positive amount.");
                return;
            }
        } catch (NumberFormatException e) {
            view.showMessage("Enter a valid opening deposit.");
            return;
        }

        // Apply the Investment Account rule.
        if (accountType.equals("Investment Account")
                && deposit < 500) {

            view.showMessage(
                    "Investment Accounts require a minimum opening deposit of P500.");
            return;
        }

        /*
         * Account creation cannot be completed yet.
         * We first need to connect this controller to the
         * customers registered in the application.
         */
        view.showMessage(
                "Details validated. Customer lookup and account saving "
                        + "still need to be connected.");
    }

    private void backToDashboard() {
        MainDashboardView dashboard = new MainDashboardView();
        dashboard.show(stage);

        new MainDashboardController(dashboard, stage);
    }
}
