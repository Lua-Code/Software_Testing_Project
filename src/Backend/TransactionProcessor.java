package Backend;

public class TransactionProcessor {
    private AccountService service;

    public TransactionProcessor(AccountService service) {
        this.service = service;
    }

    public boolean processDeposit(String accountNumber, double amount) {
        return service.deposit(accountNumber, amount);
    }

    public boolean processWithdraw(String accountNumber, double amount) {
        return service.withdraw(accountNumber, amount);
    }
}
