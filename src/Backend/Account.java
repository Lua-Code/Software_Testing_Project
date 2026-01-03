package Backend;

public class Account {
    private double balance;
    private String status;
    private String Name;
    private String AccountNumber;

    public Account(double initialBalance, String initialStatus,String initialName,String initialAccountNumber) {
        this.balance = initialBalance;
        this.status = initialStatus;
        this.Name = initialName;
        this.AccountNumber = initialAccountNumber;
    }

    public boolean deposit(double amount) {
        if (status.equals("Closed") || amount <= 0) return false;
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (status.equals("Closed") || status.equals("Suspended")) return false;
        if (amount > balance) return false;
        balance -= amount;
        return true;
    }

    public double getBalance() {
        return balance;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getName() {
        return Name;
    }

    public String getAccountNumber() {
        return AccountNumber;
    }
}
