
package BankingSystem;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

public class MainDashboardView {

    private Button openAccountButton;
    private Button depositButton;
    private Button withdrawButton;
    private Button transactionsButton;
    private Button logoutButton;

    private ListView<String> accountsList;

    public void show(Stage stage) {

        Label title = new Label("BANKING SYSTEM DASHBOARD");
        title.setStyle(
                "-fx-font-size: 26px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #142B4A;"
        );

        Label welcomeLabel = new Label("Welcome to the Banking System");
        welcomeLabel.setStyle(
                "-fx-font-size: 15px;" +
                        "-fx-text-fill: #64748B;"
        );

        Label accountsTitle = new Label("MY ACCOUNTS");
        accountsTitle.setStyle(
                "-fx-font-size: 18px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #142B4A;"
        );

        openAccountButton = new Button("Open Account");
        depositButton = new Button("Deposit");
        withdrawButton = new Button("Withdraw");
        transactionsButton = new Button("View Transactions");
        logoutButton = new Button("Logout");
        String buttonStyle =
                "-fx-background-color: #1D4ED8;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8px;" +
                        "-fx-padding: 12px 20px;" +
                        "-fx-cursor: hand;";

        openAccountButton.setStyle(buttonStyle);
        depositButton.setStyle(buttonStyle);
        withdrawButton.setStyle(buttonStyle);
        transactionsButton.setStyle(buttonStyle);

        logoutButton.setStyle(
                "-fx-background-color: #DC2626;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8px;" +
                        "-fx-padding: 12px 20px;" +
                        "-fx-cursor: hand;"
        );

        accountsList = new ListView<>();
        accountsList.setPlaceholder(
                new Label("Your saved accounts will appear here.")
        );
        accountsList.setPrefHeight(150);
        accountsList.setPrefWidth(500);
        accountsList.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 10px;" +
                        "-fx-border-color: #CBD5E1;" +
                        "-fx-border-radius: 10px;" +
                        "-fx-font-size: 13px;"
        );

        GridPane menu = new GridPane();
        menu.setAlignment(Pos.CENTER);
        menu.setHgap(15);
        menu.setVgap(15);

        menu.add(openAccountButton, 1, 0);
        menu.add(depositButton, 0, 1);
        menu.add(withdrawButton, 1, 1);
        menu.add(transactionsButton, 0, 2);
        menu.add(logoutButton, 0, 3, 2, 1);

        VBox root = new VBox(
                15,
                title,
                welcomeLabel,
                accountsTitle,
                accountsList,
                menu
        );

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #F1F5F9;");

        Scene scene = new Scene(root, 650, 600);

        stage.setTitle("WELCOME TO DASHBOARD");
        stage.setScene(scene);
        stage.show();
    }

    public void displayAccounts(List<String> accounts) {
        accountsList.setItems(
                FXCollections.observableArrayList(accounts)
        );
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
