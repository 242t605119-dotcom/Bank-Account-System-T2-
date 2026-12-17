import java.util.ArrayList;
import java.util.List;

public abstract class Account {

    private String accountNumber;
    private String holderName;
    private double balance;

    private List<Transaction> transactions = new ArrayList<>();

    public Account(String accountNumber, String holderName, double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }

        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactions() {
        return new ArrayList<>(transactions);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be greater than zero.");
        }

        balance += amount;

        transactions.add(
            new Transaction("Deposit", amount, balance)
        );
    }

    protected void deductBalance(double amount, String type) {
        balance -= amount;

        transactions.add(
            new Transaction(type, amount, balance)
        );
    }

    public abstract void withdraw(double amount)
            throws InsufficientFundsException;
}
