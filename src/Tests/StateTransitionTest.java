package Tests;

import Backend.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StateTransitionTest {

    @Test
    void depositInClosedState() {
        Account acc = new Account(100, "Closed", "Test", "1");
        assertFalse(acc.deposit(50));
    }

    @Test
    void appealSuspendedAccount() {
        Account acc = new Account(100, "Suspended", "Test", "1");
        acc.setStatus("Verified");
        assertTrue(acc.deposit(50));
    }
}
