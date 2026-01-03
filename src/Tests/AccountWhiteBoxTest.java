package Tests;

import Backend.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AccountWhiteBoxTest {

    @Test
    void closedAccountDepositPath() {
        Account acc = new Account(100, "Closed", "Test", "1");
        assertFalse(acc.deposit(50));
    }

    @Test
    void zeroDepositPath() {
        Account acc = new Account(100, "Verified", "Test", "1");
        assertFalse(acc.deposit(0));
    }

    @Test
    void validWithdrawPath() {
        Account acc = new Account(300, "Verified", "Test", "1");
        assertTrue(acc.withdraw(200));
        assertEquals(100, acc.getBalance());
    }
}
