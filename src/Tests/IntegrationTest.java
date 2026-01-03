package Tests;

import Backend.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IntegrationTest {

    @Test
    void depositFlowThroughLayers() {
        Accounts repo = new Accounts();
        Account acc = new Account(500, "Verified", "Test", "1");
        repo.save(acc);

        AccountService service = new AccountService(repo);
        Session session = new Session();
        session.login("1");

        ClientController controller = new ClientController(service, session);

        assertTrue(controller.deposit(200));
        assertEquals(700, controller.getBalance());
    }
}
