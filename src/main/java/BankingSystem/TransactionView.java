
package BankingSystem;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TransactionView {

    private TableView<Transaction> transactionTable;
    private Button backButton;
    private Label messageLabel;

    public void show(Stage stage) {

        Label title = new Label("TRANSACTION HISTORY");

        transactionTable = new TableView<>();

        TableColumn<Transaction, Integer> idColumn =
                new TableColumn<>("Transaction ID");
        idColumn.setCellValueFactory(
                new PropertyValueFactory<>("transactionId"));

        TableColumn<Transaction, String> typeColumn =
                new TableColumn<>("Transaction Type");
        typeColumn.setCellValueFactory(
                new PropertyValueFactory<>("transactionType"));

        TableColumn<Transaction, Double> amountColumn =
                new TableColumn<>("Amount (P)");
        amountColumn.setCellValueFactory(
                new PropertyValueFactory<>("amount"));

        TableColumn<Transaction, String> dateColumn =
                new TableColumn<>("Date and Time");
        dateColumn.setCellValueFactory(
                new PropertyValueFactory<>("transactionDate"));

        transactionTable.getColumns().addAll(
                idColumn, typeColumn, amountColumn, dateColumn);

        transactionTable.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        backButton = new Button("Back to Dashboard");
        messageLabel = new Label();

        VBox root = new VBox(
                15, title, transactionTable, messageLabel, backButton);

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));

        stage.setScene(new Scene(root, 750, 450));
        stage.setTitle("Banking System - Transaction History");
        stage.show();
    }

    public void setTransactions(
            ObservableList<Transaction> transactions) {
        transactionTable.setItems(transactions);
    }

    public void showMessage(String message) {
        messageLabel.setText(message);
    }

    public Button getBackButton() {
        return backButton;
    }
}
