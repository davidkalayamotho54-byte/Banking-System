
package BankingSystem;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainDashboardView {


    private Button openAccountButton;
    private Button depositButton;
    private Button withdrawButton;
    private Button transactionsButton;
    private Button logoutButton;

    public void show(Stage stage) {

        Label title = new Label("BANKING SYSTEM DASHBOARD");
        Label welcomeLabel = new Label("Welcome to the Banking System");


        openAccountButton = new Button("Open Account");
        depositButton = new Button("Deposit ");
        withdrawButton = new Button("Withdraw ");
        transactionsButton = new Button("View Transactions");
        logoutButton = new Button("Logout");

        GridPane menu = new GridPane();
        menu.setAlignment(Pos.CENTER);
        menu.setHgap(15);
        menu.setVgap(15);


        menu.add(openAccountButton, 1, 0);
        menu.add(depositButton, 0, 1);
        menu.add(withdrawButton, 1, 1);
        menu.add(transactionsButton, 0, 2);
        menu.add(logoutButton, 0, 3, 2, 1);

        VBox root = new VBox(25);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.getChildren().addAll(title, welcomeLabel, menu);

        Scene scene = new Scene(root, 600, 450);

        stage.setTitle("WELCOME TO DASHBOARD");
        stage.setScene(scene);
        stage.show();
    }



    public Button getOpenAccountButton() {
        return openAccountButton;
    }

    public Button getDepositButton() {
        return depositButton;
    }

    public Button getWithdrawButton() {
        return withdrawButton;
    }

    public Button getTransactionsButton() {
        return transactionsButton;
    }



    public Button getLogoutButton() {
        return logoutButton;
    }
}

