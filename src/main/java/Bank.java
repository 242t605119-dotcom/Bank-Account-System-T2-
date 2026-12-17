import java.util.ArrayList;
import java.util.List;

public class Bank {

    private List<Account> accounts = new ArrayList<>();

    public void openAccount(Account account) {

        for (Account existing : accounts) {
            if (existing.getAccountNumber().equals(account.getAccountNumber())) {
                throw new IllegalArgumentException(
                    "Account number already exists."
                );
            }
        }

        accounts.add(account);
        System.out.println("Account opened successfully!");
    }

    public Account findAccount(String accountNumber) {

        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }

        throw new IllegalArgumentException("Account not found.");
    }

    public void deposit(String accountNumber, double amount) {

        Account account = findAccount(accountNumber);
        account.deposit(amount);

        System.out.println("Deposit successful!");
    }

    public void withdraw(String accountNumber, double amount)
            throws InsufficientFundsException {

        Account account = findAccount(accountNumber);
        account.withdraw(amount);

        System.out.println("Withdrawal successful!");
    }

    public void transfer(
            String fromAccount,
            String toAccount,
            double amount) throws InsufficientFundsException {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Transfer amount must be greater than zero."
            );
        }

        if (fromAccount.equals(toAccount)) {
            throw new IllegalArgumentException(
                "Cannot transfer to the same account."
            );
        }

        Account sender = findAccount(fromAccount);
        Account receiver = findAccount(toAccount);

        // Withdraw first. If it fails, the receiver is unchanged.
        sender.withdraw(amount);

        try {
            receiver.deposit(amount);
        } catch (RuntimeException e) {
            sender.deposit(amount);
            throw e;
        }

        System.out.println("Transfer successful!");
    }

    public void printStatement(String accountNumber) {

        Account account = findAccount(accountNumber);

        System.out.println("\n========== ACCOUNT STATEMENT ==========");
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Holder Name: " + account.getHolderName());
        System.out.println("Current Balance: " + account.getBalance());

        System.out.println("\nDate                  Type         Amount       Balance");
        System.out.println("-------------------------------------------------------");

        for (Transaction transaction : account.getTransactions()) {
            transaction.displayTransaction();
        }
    }

    public List<Account> getAccounts() {
        return new ArrayList<>(accounts);
    }
}
