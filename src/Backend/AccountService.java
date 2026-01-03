package Backend;

public class AccountService {
    private Accounts accounts;

    public AccountService(Accounts accounts) {
        this.accounts = accounts;
    }

    public boolean deposit(String accountNumber, double amount) {
        Account account = accounts.find(accountNumber);
        return account != null && account.deposit(amount);
    }

    public boolean withdraw(String accountNumber, double amount) {
        Account account = accounts.find(accountNumber);
        return account != null && account.withdraw(amount);
    }

    public double getBalance(String accountNumber) {
        return accounts.find(accountNumber).getBalance();
    }

    public String getStatus(String accountNumber) {
        return accounts.find(accountNumber).getStatus();
    }

    public void setStatus(String accountNumber, String status) {
        accounts.find(accountNumber).setStatus(status);
    }

    public String getName(String accountNumber) {
        return accounts.find(accountNumber).getName();
    }

    public String getAccountNumber(String accountNumber) {
        return accounts.find(accountNumber).getAccountNumber();
    }
}
