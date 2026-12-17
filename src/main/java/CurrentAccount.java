public class CurrentAccount extends Account {

    private double overdraftLimit;

    public CurrentAccount(
            String accountNumber,
            String holderName,
            double balance,
            double overdraftLimit) {

        super(accountNumber, holderName, balance);

        if (overdraftLimit < 0) {
            throw new IllegalArgumentException(
                "Overdraft limit cannot be negative."
            );
        }

        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount)
            throws InsufficientFundsException {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Withdrawal amount must be greater than zero."
            );
        }

        if (getBalance() - amount < -overdraftLimit) {
            throw new InsufficientFundsException(
                "Withdrawal denied! Overdraft limit exceeded."
            );
        }

        deductBalance(amount, "Withdrawal");
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }
}
