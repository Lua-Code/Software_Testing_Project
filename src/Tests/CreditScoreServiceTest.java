package Tests;

import Backend.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CreditScoreServiceTest {

    @Test
    void eligibleScore() {
        assertTrue(new CreditScoreService().isEligible(700));
    }

    @Test
    void ineligibleScore() {
        assertFalse(new CreditScoreService().isEligible(500));
    }
}
