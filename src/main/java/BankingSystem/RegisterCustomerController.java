
package BankingSystem;

import javafx.stage.Stage;
import java.sql.SQLException;
import java.util.regex.Pattern;

public class RegisterCustomerController {

    private final RegisterCustomerView view;
    private final Stage stage;
    private final CustomerDAO customerDAO;

    public RegisterCustomerController(
            RegisterCustomerView view, Stage stage) {

        this.view = view;
        this.stage = stage;
        this.customerDAO = new CustomerDAO();

        view.getRegisterButton().setOnAction(event ->
                registerCustomer());

        view.getBackButton().setOnAction(event ->
                goBackToLogin());
    }

    private void registerCustomer() {

        String firstName = view.getFirstName().trim();
        String address = view.getAddress().trim();
        String phone = view.getPhone().trim();
        String email = view.getEmail().trim();
        String username = view.getUsername().trim();
        String password = view.getPassword();

        String employedChoice = view.getEmployed();
        String companyName = view.getCompanyName().trim();
        String companyAddress = view.getCompanyAddress().trim();

        // 1. Check required personal and login fields
        if (firstName.isEmpty() || address.isEmpty()
                || phone.isEmpty() || email.isEmpty()
                || username.isEmpty() || password.isEmpty()) {

            view.showMessage("Please fill in all required fields.");
            return;
        }

        // 2. Check employment selection
        if (employedChoice == null) {
            view.showMessage("Please select whether you are employed.");
            return;
        }

        boolean employed = employedChoice.equals("Yes");

        // 3. Employed customers must provide company details
        if (employed
                && (companyName.isEmpty()
                || companyAddress.isEmpty())) {

            view.showMessage(
                    "Please enter your company name and company address.");
            return;
        }

        // 4. Check email format
        String emailPattern =
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        if (!Pattern.matches(emailPattern, email)) {
            view.showMessage("Please enter a valid email address.");
            return;
        }

        // 5. Check password length
        if (password.length() < 8) {
            view.showMessage(
                    "Password must contain at least 8 characters.");
            return;
        }

        // 6. Save all nine values in the database
        try {
            boolean saved = customerDAO.registerCustomer(
                    firstName,
                    address,
                    phone,
                    email,
                    username,
                    password,
                    employed,
                    employed ? companyName : null,
                    employed ? companyAddress : null
            );

            if (saved) {
                view.showMessage(
                        "Registration successful! You can now log in.");
            } else {
                view.showMessage(
                        "Registration failed. Please try again.");
            }

        } catch (SQLException e) {

            if ("23505".equals(e.getSQLState())) {
                view.showMessage(
                        "That email address or username is already registered.");
            } else {
                view.showMessage(
                        "Database error: " + e.getMessage()
                                + "\nSQL State: " + e.getSQLState());

                e.printStackTrace();
            }
        }
    }

    private void goBackToLogin() {

        LogInView loginView = new LogInView();
        loginView.show(stage);

        new LogInController(loginView, stage);
    }
}
