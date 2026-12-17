import java.util.Scanner;

public class BankApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Bank bank = new Bank();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n========== BANK ACCOUNT SYSTEM ==========");
            System.out.println("1. Open Savings Account");
            System.out.println("2. Open Current Account");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Transfer Money");
            System.out.println("6. Print Account Statement");
            System.out.println("7. View All Accounts");
            System.out.println("8. Exit");

            choice = readInt("Enter your choice: ");

            try {
                switch (choice) {

                    case 1:
                        openSavingsAccount();
                        break;

                    case 2:
                        openCurrentAccount();
                        break;

                    case 3:
                        depositMoney();
                        break;

                    case 4:
                        withdrawMoney();
                        break;

                    case 5:
                        transferMoney();
                        break;

                    case 6:
                        printStatement();
                        break;

                    case 7:
                        viewAllAccounts();
                        break;

                    case 8:
                        System.out.println("Thank you for using our bank!");
                        break;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }

            } catch (InsufficientFundsException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 8);

        scanner.close();
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static double readDouble(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }

    private static String readText(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    private static void openSavingsAccount() {

        String number = readText("Enter account number: ");
        String name = readText("Enter holder name: ");
        double balance = readDouble("Enter initial balance: ");
        double minimum = readDouble("Enter minimum balance: ");
        double interest = readDouble("Enter interest rate (%): ");

        SavingsAccount account = new SavingsAccount(
            number, name, balance, minimum, interest
        );

        bank.openAccount(account);
    }

    private static void openCurrentAccount() {

        String number = readText("Enter account number: ");
        String name = readText("Enter holder name: ");
        double balance = readDouble("Enter initial balance: ");
        double overdraft = readDouble("Enter overdraft limit: ");

        CurrentAccount account = new CurrentAccount(
            number, name, balance, overdraft
        );

        bank.openAccount(account);
    }

    private static void depositMoney() {

        String number = readText("Enter account number: ");
        double amount = readDouble("Enter deposit amount: ");

        bank.deposit(number, amount);
    }

    private static void withdrawMoney()
            throws InsufficientFundsException {

        String number = readText("Enter account number: ");
        double amount = readDouble("Enter withdrawal amount: ");

        bank.withdraw(number, amount);
    }

    private static void transferMoney()
            throws InsufficientFundsException {

        String from = readText("Enter sender account number: ");
        String to = readText("Enter receiver account number: ");
        double amount = readDouble("Enter transfer amount: ");

        bank.transfer(from, to, amount);
    }

    private static void printStatement() {

        String number = readText("Enter account number: ");

        bank.printStatement(number);
    }

    private static void viewAllAccounts() {

        if (bank.getAccounts().isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }

        System.out.println("\n========== ALL BANK ACCOUNTS ==========");

        for (Account account : bank.getAccounts()) {
            System.out.println(
                "Account: " + account.getAccountNumber()
                + " | Holder: " + account.getHolderName()
                + " | Balance: " + account.getBalance()
            );
        }
    }
}
