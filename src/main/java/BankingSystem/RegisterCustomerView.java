
package BankingSystem;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class RegisterCustomerView {

    private final TextField firstNameField = new TextField();
    private final TextField addressField = new TextField();
    private final TextField phoneField = new TextField();
    private final TextField emailField = new TextField();
    private final TextField usernameField = new TextField();

    private final PasswordField passwordField = new PasswordField();

    private final ComboBox<String> employedComboBox =
            new ComboBox<>();

    private final TextField companyNameField = new TextField();
    private final TextField companyAddressField = new TextField();

    private final Button registerButton = new Button("Register");
    private final Button backButton = new Button("Back to Login");

    public RegisterCustomerView() {

        firstNameField.setPromptText("First name");
        addressField.setPromptText("Residential address");
        phoneField.setPromptText("Phone number");
        emailField.setPromptText("Email address");
        usernameField.setPromptText("Choose a username");
        passwordField.setPromptText("At least 8 characters");

        employedComboBox.getItems().addAll("Yes", "No");
        employedComboBox.setPromptText("Are you employed?");
        employedComboBox.setMaxWidth(Double.MAX_VALUE);

        companyNameField.setPromptText("Company name");
        companyAddressField.setPromptText("Company address");

        companyNameField.setDisable(true);
        companyAddressField.setDisable(true);

        employedComboBox.setOnAction(event -> {
            boolean employed =
                    "Yes".equals(employedComboBox.getValue());

            companyNameField.setDisable(!employed);
            companyAddressField.setDisable(!employed);

            if (!employed) {
                companyNameField.clear();
                companyAddressField.clear();
            }
        });
    }

    public void show(Stage stage) {

        Label title = new Label("MASSIVE BANK");
        title.setStyle(
                "-fx-font-size: 28px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #142B4A;"
        );

        Label subtitle = new Label("Create Your Account");
        subtitle.setStyle(
                "-fx-font-size: 18px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #334155;"
        );

        Label description = new Label(
                "Enter your details to register for banking services."
        );
        description.setWrapText(true);
        description.setStyle(
                "-fx-font-size: 12px;" +
                        "-fx-text-fill: #64748B;"
        );

        GridPane form = new GridPane();
        form.setAlignment(Pos.CENTER);
        form.setHgap(12);
        form.setVgap(10);
        form.setPadding(new Insets(20));
        form.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-color: #E2E8F0;" +
                        "-fx-border-radius: 12;"
        );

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

        form.add(new Label("Employed?:"), 0, 6);
        form.add(employedComboBox, 1, 6);

        form.add(new Label("Company name:"), 0, 7);
        form.add(companyNameField, 1, 7);

        form.add(new Label("Company address:"), 0, 8);
        form.add(companyAddressField, 1, 8);

        TextField[] fields = {
                firstNameField,
                addressField,
                phoneField,
                emailField,
                usernameField,
                companyNameField,
                companyAddressField
        };

        for (TextField field : fields) {
            field.setPrefWidth(280);
            field.setPrefHeight(36);
            field.setStyle(
                    "-fx-background-radius: 6;" +
                            "-fx-border-radius: 6;" +
                            "-fx-border-color: #CBD5E1;" +
                            "-fx-padding: 8;"
            );
        }

        passwordField.setPrefWidth(280);
        passwordField.setPrefHeight(36);
        passwordField.setStyle(
                "-fx-background-radius: 6;" +
                        "-fx-border-radius: 6;" +
                        "-fx-border-color: #CBD5E1;" +
                        "-fx-padding: 8;"
        );

        employedComboBox.setPrefWidth(280);
        employedComboBox.setPrefHeight(36);

        for (Node node : form.getChildren()) {
            if (node instanceof Label) {
                node.setStyle(
                        "-fx-text-fill: #334155;" +
                                "-fx-font-weight: bold;"
                );
            }
        }

        registerButton.setMaxWidth(Double.MAX_VALUE);
        registerButton.setPrefHeight(42);
        registerButton.setStyle(
                "-fx-background-color: #1D4ED8;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 14px;" +
                        "-fx-background-radius: 7;" +
                        "-fx-cursor: hand;"
        );

        backButton.setMaxWidth(Double.MAX_VALUE);
        backButton.setPrefHeight(38);
        backButton.setStyle(
                "-fx-background-color: #E2E8F0;" +
                        "-fx-text-fill: #142B4A;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 7;" +
                        "-fx-cursor: hand;"
        );

        // Both existing buttons are placed inside this container.
        VBox buttons = new VBox(10, registerButton, backButton);
        buttons.setAlignment(Pos.CENTER);
        buttons.setMaxWidth(280);

        VBox root = new VBox(
                12,
                title,
                subtitle,
                description,
                form,
                buttons
        );

        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #F1F5F9;");

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle(
                "-fx-background: #F1F5F9;" +
                        "-fx-background-color: #F1F5F9;"
        );

        Scene scene = new Scene(scrollPane, 700, 750);

        stage.setTitle("MASSIVE BANK | Customer Registration");
        stage.setMinWidth(650);
        stage.setMinHeight(600);
        stage.setScene(scene);
        stage.show();
    }

    public String getFirstName() {
        return firstNameField.getText();
    }

    public String getAddress() {
        return addressField.getText();
    }

    public String getPhone() {
        return phoneField.getText();
    }

    public String getEmail() {
        return emailField.getText();
    }

    public String getUsername() {
        return usernameField.getText();
    }

    public String getPassword() {
        return passwordField.getText();
    }

    public String getEmployed() {
        return employedComboBox.getValue();
    }

    public String getCompanyName() {
        return companyNameField.getText();
    }

    public String getCompanyAddress() {
        return companyAddressField.getText();
    }

    public Button getRegisterButton() {
        return registerButton;
    }

    public Button getBackButton() {
        return backButton;
    }

    public void showMessage(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Customer Registration");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
