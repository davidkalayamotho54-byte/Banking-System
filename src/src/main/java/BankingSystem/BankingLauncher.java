package BankingSystem;

import javafx.application.Application;
import javafx.stage.Stage;

public class BankingLauncher extends Application {

    @Override
    public void start(Stage stage) {
        LogInView loginView = new LogInView();

        loginView.show(stage);

        new LogInController(loginView, stage);
    }
}