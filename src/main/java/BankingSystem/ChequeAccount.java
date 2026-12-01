
package BankingSystem;

public class ChequeAccount extends Account {

    public ChequeAccount(int accountNumber, double balance,
                         String branch, Customer customer) {

        super(accountNumber, balance, branch, customer);

        if (!customer.isEmployed()) {
            throw new IllegalArgumentException(
                    "A Cheque Account can only be opened by an employed customer."
            );
        }

        if (customer.getCompanyName() == null
                || customer.getCompanyName().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Company name is required for a Cheque Account."
            );
        }

        if (customer.getCompanyAddress() == null
                || customer.getCompanyAddress().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Company address is required for a Cheque Account."
            );
        }
    }
}
