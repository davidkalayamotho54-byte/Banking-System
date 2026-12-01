package BankingSystem;

import javafx.stage.Stage;
import java.util.regex.Pattern;

public class RegisterCustomerController {

    private final RegisterCustomerView view;
    private final Stage stage;

    public RegisterCustomerController(
            RegisterCustomerView view, Stage stage) {

        this.view = view;
        this.stage = stage;

        view.getRegisterButton().setOnAction(event ->
                registerCustomer());

        view.getBackButton().setOnAction(event ->
                goBackToLogin());
    }

    private void registerCustomer() {

        String firstName = view.getFirstName();
        String address = view.getAddress();
        String phone = view.getPhone();
        String email = view.getEmail();
        String username = view.getUsername();
        String password = view.getPassword();

        // Check that no required field is empty
        if (firstName.isEmpty() || address.isEmpty()
                || phone.isEmpty() || email.isEmpty()
                || username.isEmpty() || password.isEmpty()) {

            view.showMessage("Please fill in all fields.");
            return;
        }

        // Check the email format
        String emailPattern =
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        if (!Pattern.matches(emailPattern, email)) {
            view.showMessage(
                    "Please enter a valid email address.");
            return;
        }

        // Require at least eight password characters
        if (password.length() < 8) {
            view.showMessage(
                    "Password must contain at least 8 characters.");
            return;
        }

        // Database saving will be added later
        view.showMessage(
                "Validation successful! Database saving is not connected yet.");
    }

    private void goBackToLogin() {

        LogInView loginView = new LogInView();
        loginView.show(stage);

        new LogInController(loginView, stage);
    }
}