package atm;

import java.util.HashMap;
import java.util.Map;

public class Bank {

    private Map<String, Account> accounts = new HashMap<>();

    public Bank() {
        // Pre-loaded demo accounts
        accounts.put("1234", new Account("1234", "2004", "Riya Jawade",  25000.00));
        accounts.put("5678", new Account("5678", "1991", "Rajesh Jawade",  100000.00));
        accounts.put("9999", new Account("9999", "1994", "Manjusha Jawade",  50000.00));
    }

    public Account findAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }
}
