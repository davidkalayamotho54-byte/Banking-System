package BankingSystem;

public class InvestmentAccount extends Account implements Payable {

    private static final double INTEREST_RATE = 0.05;

    public InvestmentAccount(int accountNumber, double balance,
                             String branch, Customer customer) {

        super(accountNumber, balance, branch, customer);

        if (balance < 500) {
            throw new IllegalArgumentException(
                    "Minimum opening deposit is P500."
            );
        }
    }

    @Override
    public void payInterest() {
        double interest = getBalance() * INTEREST_RATE;
        deposit(interest);
    }
}