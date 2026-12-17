public class SavingsAccount extends Account {

    private double minimumBalance;
    private double interestRate;

    public SavingsAccount(
            String accountNumber,
            String holderName,
            double balance,
            double minimumBalance,
            double interestRate) {

        super(accountNumber, holderName, balance);

        if (minimumBalance < 0 || balance < minimumBalance) {
            throw new IllegalArgumentException(
                "Initial balance must meet the minimum balance."
            );
        }

        if (interestRate < 0) {
            throw new IllegalArgumentException(
                "Interest rate cannot be negative."
            );
        }

        this.minimumBalance = minimumBalance;
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount)
            throws InsufficientFundsException {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Withdrawal amount must be greater than zero."
            );
        }

        if (getBalance() - amount < minimumBalance) {
            throw new InsufficientFundsException(
                "Withdrawal denied! Minimum balance must be maintained."
            );
        }

        deductBalance(amount, "Withdrawal");
    }

    public double calculateInterest() {
        return getBalance() * interestRate / 100;
    }

    public double getMinimumBalance() {
        return minimumBalance;
    }

    public double getInterestRate() {
        return interestRate;
    }
}
