
package BankingSystem;

import javafx.stage.Stage;
import java.sql.SQLException;

public class LogInController {

    private final LogInView loginView;
    private final Stage stage;
    private final CustomerDAO customerDAO;

    public LogInController(LogInView loginView, Stage stage) {
        this.loginView = loginView;
        this.stage = stage;
        this.customerDAO = new CustomerDAO();

        loginView.getLoginButton().setOnAction(event -> login());

        loginView.getRegisterButton().setOnAction(event -> {
            RegisterCustomerView registerView =
                    new RegisterCustomerView();

            registerView.show(stage);

            new RegisterCustomerController(registerView, stage);
        });
    }

    private void login() {
        String username = loginView.getUsername().trim();
        String password = loginView.getPassword();

        if (username.isEmpty() || password.isEmpty()) {
            loginView.showMessage(
                    "Please enter your username and password.");
            return;
        }

        try {
            boolean authenticated =
                    customerDAO.authenticate(username, password);

            if (authenticated) {

                // Retrieve the logged-in customer's details.
                Customer customer =
                        customerDAO.findByUsername(username);

                if (customer == null) {
                    loginView.showMessage(
                            "Unable to retrieve your customer details.");
                    return;
                }

                // Open the dashboard with the logged-in customer.
                MainDashboardView dashboard =
                        new MainDashboardView();

                dashboard.show(stage);

                new MainDashboardController(dashboard, stage, customer);

            } else {
                loginView.showMessage(
                        "Invalid username or password.");
            }

        } catch (SQLException e) {
            loginView.showMessage(
                    "Unable to connect to the database. Please try again.");

            e.printStackTrace();
        }
    }
}
