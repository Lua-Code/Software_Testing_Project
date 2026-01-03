package Frontend;

import Backend.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class TransactionView extends VBox {

    public TransactionView(ClientController controller, NotificationView notify, Label balanceLabel) {
        setSpacing(15);
        setPadding(new Insets(20));
        setAlignment(Pos.CENTER);
        setStyle("-fx-background-color: #f5f5f5; -fx-background-radius: 10;");

        Label title = new Label("Transaction");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Label amountLabel = new Label("Amount:");

        TextField amountField = new TextField();
        amountField.setPromptText("Enter amount");
        amountField.setPrefWidth(250);

        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);

        Button deposit = new Button("Deposit");
        Button withdraw = new Button("Withdraw");

        deposit.setOnAction(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText());
                boolean ok = controller.deposit(amount);
                notify.show(ok ? "Deposit successful" : "Deposit failed");
                balanceLabel.setText("Balance: " + controller.getBalance());
                amountField.clear();
            } catch (NumberFormatException ex) {
                notify.show("Invalid amount");
            }
        });

        withdraw.setOnAction(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText());
                boolean ok = controller.withdraw(amount);
                notify.show(ok ? "Withdraw successful" : "Withdraw failed");
                balanceLabel.setText("Balance: " + controller.getBalance());
                amountField.clear();
            } catch (NumberFormatException ex) {
                notify.show("Invalid amount");
            }
        });

        buttonBox.getChildren().addAll(deposit, withdraw);
        getChildren().addAll(title, amountLabel, amountField, buttonBox);
    }
}
