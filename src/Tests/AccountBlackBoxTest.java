package Tests;

import Backend.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AccountBlackBoxTest {

    @Test
    void depositNegativeAmount() {
        Account acc = new Account(1000, "Verified", "Test", "1");
        assertFalse(acc.deposit(-100));
    }

    @Test
    void depositValidAmount() {
        Account acc = new Account(1000, "Verified", "Test", "1");
        assertTrue(acc.deposit(200));
        assertEquals(1200, acc.getBalance());
    }

    @Test
    void withdrawOverdraft() {
        Account acc = new Account(500, "Verified", "Test", "1");
        assertFalse(acc.withdraw(600));
    }

    @Test
    void withdrawSuspended() {
        Account acc = new Account(500, "Suspended", "Test", "1");
        assertFalse(acc.withdraw(100));
    }
}
