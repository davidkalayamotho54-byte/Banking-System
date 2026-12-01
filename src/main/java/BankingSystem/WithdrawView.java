
package BankingSystem;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class WithdrawView {

    private TextField accountNumberField;
    private TextField amountField;
    private Button withdrawButton;
    private Button backButton;
    private Label messageLabel;

    public void show(Stage stage) {

        Label title = new Label("WITHDRAW MONEY");

        accountNumberField = new TextField();
        accountNumberField.setPromptText("Enter account number");

        amountField = new TextField();
        amountField.setPromptText("Enter amount in Pula (P)");

        withdrawButton = new Button("Withdraw");
        backButton = new Button("Back to Dashboard");
        messageLabel = new Label();

        GridPane form = new GridPane();
        form.setAlignment(Pos.CENTER);
        form.setHgap(10);
        form.setVgap(15);

        form.add(new Label("Account number:"), 0, 0);
        form.add(accountNumberField, 1, 0);

        form.add(new Label("Withdrawal amount (P):"), 0, 1);
        form.add(amountField, 1, 1);

        form.add(withdrawButton, 1, 2);
        form.add(backButton, 1, 3);

        VBox root = new VBox(20, title, form, messageLabel);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(25));

        stage.setScene(new Scene(root, 550, 400));
        stage.setTitle("Banking System - Withdraw");
        stage.show();
    }

    public String getAccountNumber() {
        return accountNumberField.getText().trim();
    }

    public String getAmount() {
        return amountField.getText().trim();
    }

    public Button getWithdrawButton() {
        return withdrawButton;
    }

    public Button getBackButton() {
        return backButton;
    }

    public void showMessage(String message) {
        messageLabel.setText(message);
    }
}
