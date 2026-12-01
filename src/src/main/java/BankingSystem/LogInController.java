package BankingSystem;

import javafx.stage.Stage;

public class LogInController {

    private final LogInView loginView;
    private final Stage stage;

    public LogInController(LogInView loginView, Stage stage) {
        this.loginView = loginView;
        this.stage = stage;

        loginView.getLoginButton().setOnAction(event -> login());

        loginView.getRegisterButton().setOnAction(event -> {
            RegisterCustomerView registerView =
                    new RegisterCustomerView();

            registerView.show(stage);

            new RegisterCustomerController(registerView, stage);
        });
    }

    private void login() {
        String username = loginView.getUsername();
        String password = loginView.getPassword();

        if (username.isEmpty() || password.isEmpty()) {
            loginView.showMessage(
                    "Please enter your username and password.");
            return;
        }

        if (username.equals("admin") && password.equals("admin123")) {
            MainDashboardView dashboard = new MainDashboardView();

            dashboard.show(stage);

            new MainDashboardController(dashboard, stage);
        } else {
            loginView.showMessage("Invalid username or password.");
        }
    }
}