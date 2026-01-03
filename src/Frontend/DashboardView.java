package Frontend;

import Backend.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class DashboardView extends VBox {
    public DashboardView(ClientController controller) {
        setSpacing(0);
        setPadding(new Insets(20));
        setAlignment(Pos.CENTER);

        VBox innerContainer = new VBox(15);
        innerContainer.setStyle("-fx-border-color: black; -fx-border-width: 3; -fx-border-radius: 15; " +
                "-fx-background-color: #f0f0f0; -fx-background-radius: 15;");
        innerContainer.setPadding(new Insets(20));
        innerContainer.setMaxWidth(600);

        Label title = new Label("Client Account");
        title.setMaxWidth(Double.MAX_VALUE);
        title.setAlignment(Pos.CENTER);
        title.setStyle("-fx-font-size: 32px; -fx-font-weight: bold;");

        GridPane infoGrid = new GridPane();
        infoGrid.setHgap(15);
        infoGrid.setVgap(15);
        infoGrid.setAlignment(Pos.CENTER);

        Label clientNameLabel = new Label("Client Name");
        clientNameLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Label accountNumberLabel = new Label("Account Number");
        accountNumberLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Label balanceLabel = new Label("Balance");
        balanceLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        TextField clientNameField = new TextField(controller.getName());
        clientNameField.setEditable(false);
        clientNameField.setPrefWidth(280);
        clientNameField.setStyle("-fx-font-size: 16px; -fx-padding: 10; " +
                "-fx-background-color: white; -fx-border-color: #888; " +
                "-fx-border-width: 2; -fx-border-radius: 8; -fx-background-radius: 8;");

        TextField accountNumberField = new TextField(controller.getAccountNumber());
        accountNumberField.setEditable(false);
        accountNumberField.setPrefWidth(280);
        accountNumberField.setStyle("-fx-font-size: 16px; -fx-padding: 10; " +
                "-fx-background-color: white; -fx-border-color: #888; " +
                "-fx-border-width: 2; -fx-border-radius: 8; -fx-background-radius: 8;");

        TextField balanceField = new TextField(String.format("$%,.2f", controller.getBalance()));
        balanceField.setEditable(false);
        balanceField.setPrefWidth(280);
        balanceField.setStyle("-fx-font-size: 16px; -fx-padding: 10; " +
                "-fx-background-color: white; -fx-border-color: #888; " +
                "-fx-border-width: 2; -fx-border-radius: 8; -fx-background-radius: 8;");

        infoGrid.add(clientNameLabel, 0, 0);
        infoGrid.add(clientNameField, 1, 0);
        infoGrid.add(accountNumberLabel, 0, 1);
        infoGrid.add(accountNumberField, 1, 1);
        infoGrid.add(balanceLabel, 0, 2);
        infoGrid.add(balanceField, 1, 2);

        Label statusLabel = new Label(controller.getStatus());
        statusLabel.setMaxWidth(Double.MAX_VALUE);
        statusLabel.setAlignment(Pos.CENTER);
        statusLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        GridPane buttonGrid = new GridPane();
        buttonGrid.setHgap(15);
        buttonGrid.setVgap(15);
        buttonGrid.setAlignment(Pos.CENTER);

        Button deposit = new Button("Deposit");
        Button withdraw = new Button("Withdraw");
        Button transfer = new Button("Transfer");
        Button viewStatement = new Button("View Statement");

        String buttonStyle = "-fx-font-size: 18px; -fx-padding: 15px 40px; " +
                "-fx-background-color: #d0d0d0; -fx-border-color: #888; " +
                "-fx-border-width: 2; -fx-border-radius: 10; -fx-background-radius: 10; " +
                "-fx-cursor: hand; -fx-min-width: 170;";

        deposit.setStyle(buttonStyle);
        withdraw.setStyle(buttonStyle);
        transfer.setStyle(buttonStyle);
        viewStatement.setStyle(buttonStyle);
        viewStatement.setMaxWidth(Double.MAX_VALUE);

        buttonGrid.add(deposit, 0, 0);
        buttonGrid.add(withdraw, 1, 0);
        buttonGrid.add(transfer, 2, 0);
        buttonGrid.add(viewStatement, 0, 1, 3, 1);

        Label notificationLabel = new Label("");
        notificationLabel.setMaxWidth(Double.MAX_VALUE);
        notificationLabel.setAlignment(Pos.CENTER);
        notificationLabel.setMinHeight(50);
        notificationLabel.setStyle("-fx-font-size: 16px; -fx-padding: 15; " +
                "-fx-border-color: #888; -fx-border-width: 2; " +
                "-fx-border-radius: 10; -fx-background-color: white; -fx-background-radius: 10;");
        notificationLabel.setVisible(false);

        deposit.setOnAction(e -> {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Deposit");
            dialog.setHeaderText("Enter deposit amount:");
            dialog.setContentText("Amount:");

            dialog.showAndWait().ifPresent(amount -> {
                try {
                    boolean ok = controller.deposit(Double.parseDouble(amount));
                    notificationLabel.setText(ok ? "Deposit successful." : "Deposit failed.");
                    notificationLabel.setVisible(true);
                    balanceField.setText(String.format("$%,.2f", controller.getBalance()));
                } catch (NumberFormatException ex) {
                    notificationLabel.setText("Invalid amount.");
                    notificationLabel.setVisible(true);
                }
            });
        });

        withdraw.setOnAction(e -> {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Withdraw");
            dialog.setHeaderText("Enter withdrawal amount:");
            dialog.setContentText("Amount:");

            dialog.showAndWait().ifPresent(amount -> {
                try {
                    boolean ok = controller.withdraw(Double.parseDouble(amount));
                    notificationLabel.setText(ok ? "Withdraw successful." : "Withdraw failed.");
                    notificationLabel.setVisible(true);
                    balanceField.setText(String.format("$%,.2f", controller.getBalance()));
                } catch (NumberFormatException ex) {
                    notificationLabel.setText("Invalid amount.");
                    notificationLabel.setVisible(true);
                }
            });
        });

        transfer.setOnAction(e -> {
            notificationLabel.setText("Transfer feature coming soon.");
            notificationLabel.setVisible(true);
        });

        viewStatement.setOnAction(e -> {
            notificationLabel.setText("Statement view coming soon.");
            notificationLabel.setVisible(true);
        });

        innerContainer.getChildren().addAll(title, infoGrid, statusLabel, buttonGrid, notificationLabel);
        getChildren().add(innerContainer);
    }
}
