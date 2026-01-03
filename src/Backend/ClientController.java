package Backend;

public class ClientController {
    private TransactionProcessor processor;
    private AccountService service;
    private Session session;

    public ClientController(AccountService service, Session session) {
        this.service = service;
        this.session = session;
        this.processor = new TransactionProcessor(service);
    }

    public boolean deposit(double amount) {
        return processor.processDeposit(session.getAccountNumber(), amount);
    }

    public boolean withdraw(double amount) {
        return processor.processWithdraw(session.getAccountNumber(), amount);
    }

    public double getBalance() {
        return service.getBalance(session.getAccountNumber());
    }

    public String getStatus() {
        return service.getStatus(session.getAccountNumber());
    }

    public String getName() {
        return service.getName(session.getAccountNumber());
    }

    public String getAccountNumber() {
        return session.getAccountNumber();
    }
}
