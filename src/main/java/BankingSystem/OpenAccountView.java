package BankingSystem;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class OpenAccountView {

    private TextField branchField;
    private ComboBox<String> accountTypeBox;
    private TextField depositField;
    private Button openButton;
    private Button backButton;
    private Label messageLabel;

    public void show(Stage stage) {

        Label title = new Label("OPEN BANK ACCOUNT");

        branchField = new TextField();
        branchField.setPromptText("Enter branch");

        accountTypeBox = new ComboBox<>();
        accountTypeBox.getItems().addAll(
                "Savings Account",
                "Investment Account",
                "Cheque Account"
        );
        accountTypeBox.setPromptText("Select account type");

        depositField = new TextField();
        depositField.setPromptText("Enter opening deposit (P)");

        openButton = new Button("Open Account");
        backButton = new Button("Back to Dashboard");
        messageLabel = new Label();
        messageLabel.setWrapText(true);

        GridPane form = new GridPane();
        form.setAlignment(Pos.CENTER);
        form.setHgap(10);
        form.setVgap(15);

        form.add(new Label("Account type:"), 0, 0);
        form.add(accountTypeBox, 1, 0);

        form.add(new Label("Opening deposit (P):"), 0, 1);
        form.add(depositField, 1, 1);

        form.add(new Label("Branch:"), 0, 2);
        form.add(branchField, 1, 2);

        form.add(openButton, 1, 3);
        form.add(backButton, 1, 4);

        VBox root = new VBox(20, title, form, messageLabel);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(25));

        Scene scene = new Scene(root, 600, 400);

        stage.setScene(scene);
        stage.setTitle("Banking System - Open Account");
        stage.show();
    }

    public String getBranch() {
        return branchField.getText().trim();
    }

    public String getAccountType() {
        return accountTypeBox.getValue();
    }

    public String getDeposit() {
        return depositField.getText().trim();
    }

    public Button getOpenButton() {
        return openButton;
    }

    public Button getBackButton() {
        return backButton;
    }

    public void showMessage(String message) {
        messageLabel.setText(message);
    }
}