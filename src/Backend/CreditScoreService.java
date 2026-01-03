package Backend;

public class CreditScoreService {
    public boolean isEligible(int score) {
        return score >= 600;
    }
}

