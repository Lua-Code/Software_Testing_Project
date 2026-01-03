package Frontend;

import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import java.util.function.Consumer;

public class LoginView extends VBox {
    public LoginView(Consumer<String> onLogin) {
        TextField accountField = new TextField();
        accountField.setPromptText("Account Number");

        Button login = new Button("Login");

        login.setOnAction(e -> onLogin.accept(accountField.getText()));

        getChildren().addAll(accountField, login);
    }
}
