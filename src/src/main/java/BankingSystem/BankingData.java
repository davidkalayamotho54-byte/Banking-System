
package BankingSystem;

import java.util.ArrayList;
import java.util.List;

public class BankingData {

    private static final List<Account> accounts = new ArrayList<>();

    public static void addAccount(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null.");
        }

        if (findAccount(account.getAccountNumber()) != null) {
            throw new IllegalArgumentException(
                    "This account number already exists.");
        }

        accounts.add(account);
    }

    public static Account findAccount(int accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }

        return null;
    }
}