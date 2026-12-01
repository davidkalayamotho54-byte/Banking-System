package BankingSystem;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class RegisterCustomerView {

    private TextField firstNameField;
    private TextField addressField;
    private TextField phoneField;
    private TextField emailField;
    private TextField usernameField;
    private PasswordField passwordField;

    private Button registerButton;
    private Button backButton;
    private Label messageLabel;

    public void show(Stage stage) {

        Label title = new Label("CUSTOMER REGISTRATION");

        firstNameField = new TextField();
        addressField = new TextField();
        phoneField = new TextField();
        emailField = new TextField();
        usernameField = new TextField();
        passwordField = new PasswordField();

        firstNameField.setPromptText("Enter first name");
        addressField.setPromptText("Enter address");
        phoneField.setPromptText("Enter phone number");
        emailField.setPromptText("Enter email");
        usernameField.setPromptText("Choose username");
        passwordField.setPromptText("Choose password");

        registerButton = new Button("Register");
        backButton = new Button("Back to Login");
        messageLabel = new Label();

        GridPane form = new GridPane();
        form.setAlignment(Pos.CENTER);
        form.setHgap(10);
        form.setVgap(12);

        form.add(new Label("First name:"), 0, 0);
        form.add(firstNameField, 1, 0);

        form.add(new Label("Address:"), 0, 1);
        form.add(addressField, 1, 1);

        form.add(new Label("Phone:"), 0, 2);
        form.add(phoneField, 1, 2);

        form.add(new Label("Email:"), 0, 3);
        form.add(emailField, 1, 3);

        form.add(new Label("Username:"), 0, 4);
        form.add(usernameField, 1, 4);

        form.add(new Label("Password:"), 0, 5);
        form.add(passwordField, 1, 5);

        form.add(registerButton, 1, 6);
        form.add(backButton, 1, 7);

        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(25));
        root.getChildren().addAll(title, form, messageLabel);

        Scene scene = new Scene(root, 550, 550);

        stage.setTitle("Banking System - Customer Registration");
        stage.setScene(scene);
        stage.show();
    }

    public String getFirstName() {
        return firstNameField.getText().trim();
    }

    public String getAddress() {
        return addressField.getText().trim();
    }

    public String getPhone() {
        return phoneField.getText().trim();
    }

    public String getEmail() {
        return emailField.getText().trim();
    }

    public String getUsername() {
        return usernameField.getText().trim();
    }

    public String getPassword() {
        return passwordField.getText();
    }

    public Button getRegisterButton() {
        return registerButton;
    }

    public Button getBackButton() {
        return backButton;
    }

    public void showMessage(String message) {
        messageLabel.setText(message);
    }
}