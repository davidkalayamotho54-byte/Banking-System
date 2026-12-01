package BankingSystem;

import javafx.stage.Stage;
import java.sql.SQLException;

public class OpenAccountController {

    private final OpenAccountView accountView;
    private final Stage stage;
    private final Customer customer;
    private final AccountDAO accountDAO = new AccountDAO();

    public OpenAccountController(
            OpenAccountView accountView,
            Stage stage,
            Customer customer) {

        this.accountView = accountView;
        this.stage = stage;
        this.customer = customer;

        accountView.getOpenButton()
                .setOnAction(event -> openAccount());

        accountView.getBackButton().setOnAction(event -> {
            MainDashboardView dashboard = new MainDashboardView();
            dashboard.show(stage);
            new MainDashboardController(dashboard, stage, customer);
        });
    }

    private void openAccount() {
        try {
            // Get the logged-in customer's ID automatically.
            long customerId = customer.getCustomerId();

            // Read the details entered by the customer.
            double deposit = Double.parseDouble(
                    accountView.getDeposit().trim());

            String branch = accountView.getBranch().trim();
            String selectedType = accountView.getAccountType();

            // Validate the opening deposit.
            if (!Double.isFinite(deposit) || deposit <= 0) {
                accountView.showMessage(
                        "Opening deposit must be greater than P0.");
                return;
            }

            // Validate the branch.
            if (branch.isEmpty()) {
                accountView.showMessage("Please enter a branch.");
                return;
            }

            // Validate the selected account type.
            if (selectedType == null) {
                accountView.showMessage(
                        "Please select an account type.");
                return;
            }

            String databaseType;

            switch (selectedType) {
                case "Savings Account" ->
                        databaseType = "Savings";

                case "Investment Account" -> {
                    if (deposit < 500) {
                        accountView.showMessage(
                                "Investment Account requires at least P500.");
                        return;
                    }
                    databaseType = "Investment";
                }

                case "Cheque Account" ->
                        databaseType = "Cheque";

                default -> {
                    accountView.showMessage(
                            "Invalid account type selected.");
                    return;
                }
            }

            // The database generates the account number.
            int generatedAccountNumber = accountDAO.createAccount(
                    customerId,
                    databaseType,
                    deposit,
                    branch
            );

            accountView.showMessage(
                    "Account opened successfully! Your account number is: "
                            + generatedAccountNumber
            );

        } catch (NumberFormatException e) {
            accountView.showMessage(
                    "Please enter a valid opening deposit.");

        } catch (IllegalArgumentException e) {
            accountView.showMessage(e.getMessage());

        } catch (SQLException e) {
            accountView.showMessage(
                    "Database error while opening the account.");
            e.printStackTrace();
        }
    }
}