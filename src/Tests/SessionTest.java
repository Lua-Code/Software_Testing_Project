package Tests;

import Backend.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SessionTest {

    @Test
    void loginLogoutFlow() {
        Session session = new Session();
        assertFalse(session.isLoggedIn());
        session.login("123");
        assertTrue(session.isLoggedIn());
        assertEquals("123", session.getAccountNumber());
        session.logout();
        assertFalse(session.isLoggedIn());
    }
}
