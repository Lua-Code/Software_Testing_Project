package Backend;

public class Session {
    private String currentAccountNumber;

    public void login(String accountNumber) {
        this.currentAccountNumber = accountNumber;
    }

    public void logout() {
        this.currentAccountNumber = null;
    }

    public boolean isLoggedIn() {
        return currentAccountNumber != null;
    }

    public String getAccountNumber() {
        return currentAccountNumber;
    }
}
