import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import Backend.*;
import Frontend.*;

public class AppMain extends Application {
    @Override
    public void start(Stage stage) {
        Accounts accounts = new Accounts();

        Account account = new Account(
                1000,
                "Verified",
                "Kevin David",
                "123456789"
        );

        accounts.save(account);

        AccountService service = new AccountService(accounts);

        Session session = new Session();
        session.login("123456789");

        ClientController controller =
                new ClientController(service, session);

        DashboardView dashboard = new DashboardView(controller);

        stage.setScene(new Scene(dashboard, 600, 450));
        stage.setTitle("Banking System");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
