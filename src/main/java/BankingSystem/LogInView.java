package BankingSystem;
import javafx.scene.layout.HBox;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LogInView {

    private TextField usernameField;
    private PasswordField passwordField;
    private Button loginButton;
    private Button registerButton;
    private Label messageLabel;

    public void show(Stage stage) {

        Label title = new Label("MASSIVE BANK");
        title.setStyle(
                "-fx-font-size: 30px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #142B4A;"
        );

        Label subtitle = new Label("Welcome back");
        subtitle.setStyle(
                "-fx-font-size: 18px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #334155;"
        );

        Label description = new Label("Sign in to access your banking account");
        description.setWrapText(true);
        description.setStyle(
                "-fx-font-size: 13px;" +
                        "-fx-text-fill: #64748B;"
        );

        usernameField = new TextField();
        usernameField.setPromptText("Enter username");

        passwordField = new PasswordField();
        passwordField.setPromptText("Enter password");

        loginButton = new Button("Login");
        registerButton = new Button("Register");
        messageLabel = new Label();
        usernameField.setPrefHeight(44);
        usernameField.setMaxWidth(300);
        usernameField.setStyle(
                "-fx-background-radius: 8px;" +
                        "-fx-border-radius: 8px;" +
                        "-fx-border-color: #CBD5E1;" +
                        "-fx-font-size: 13px;" +
                        "-fx-padding: 10px;"
        );

        passwordField.setPrefHeight(44);
        passwordField.setMaxWidth(300);
        passwordField.setStyle(
                "-fx-background-radius: 8px;" +
                        "-fx-border-radius: 8px;" +
                        "-fx-border-color: #CBD5E1;" +
                        "-fx-font-size: 13px;" +
                        "-fx-padding: 10px;"
        );

        loginButton.setPrefHeight(44);
        loginButton.setMaxWidth(300);
        loginButton.setStyle(
                "-fx-background-color: #1D4ED8;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8px;" +
                        "-fx-cursor: hand;"
        );

        registerButton.setPrefHeight(40);
        registerButton.setMaxWidth(300);
        registerButton.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-text-fill: #1D4ED8;" +
                        "-fx-font-size: 13px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-border-color: #CBD5E1;" +
                        "-fx-border-radius: 8px;" +
                        "-fx-background-radius: 8px;" +
                        "-fx-cursor: hand;"
        );

        messageLabel.setStyle(
                "-fx-text-fill: #DC2626;" +
                        "-fx-font-size: 12px;"
        );
        messageLabel.setWrapText(true);


        Label footer = new Label("SECURE BANKING SYSTEM");
        footer.setStyle(
                "-fx-text-fill: #94A3B8;" +
                        "-fx-font-size: 10px;" +
                        "-fx-letter-spacing: 2px;"
        );

        VBox root = new VBox(
                14,
                title,
                subtitle,
                description,
                usernameField,
                passwordField,
                loginButton,
                registerButton,
                messageLabel,
                footer
        );

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(35));
        root.setStyle("-fx-background-color: #F1F5F9;");

        Scene scene = new Scene(root, 500, 500);

        stage.setTitle("MASSIVE BANK | Login");
        stage.setMinWidth(500);
        stage.setMinHeight(500);
        stage.setScene(scene);
        stage.show();
    }

    public String getUsername() {
        return usernameField.getText().trim();
    }

    public String getPassword() {
        return passwordField.getText();
    }

    public Button getLoginButton() {
        return loginButton;
    }

    public Button getRegisterButton() {
        return registerButton;
    }

    public void showMessage(String message) {
        messageLabel.setText(message);
    }
}