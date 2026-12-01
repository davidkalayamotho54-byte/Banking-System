
package BankingSystem;

public class SavingsAccount extends Account implements Payable {

    private static final double INTEREST_RATE = 0.0005;

    public SavingsAccount(int accountNumber, double balance,
                          String branch, Customer customer) {
        super(accountNumber, balance, branch, customer);
    }

    @Override
    public void withdraw(double amount) {
        throw new UnsupportedOperationException(
                "Withdrawals are not allowed from a savings account."
        );
    }

    @Override
    public void payInterest() {
        double interest = getBalance() * INTEREST_RATE;
        deposit(interest);
    }
}