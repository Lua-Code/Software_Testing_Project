package Backend;

import java.util.HashMap;
import java.util.Map;

public class Accounts {
    private Map<String, Account> accounts = new HashMap<>();

    public void save(Account account) {
        accounts.put(account.getAccountNumber(), account);
    }

    public Account find(String accountNumber) {
        return accounts.get(accountNumber);
    }
}
