
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BankTest {

    @Test
    void testDeposit() {
        SavingsAccount account =
                new SavingsAccount("101", "Nandhini", 5000, 1000, 5);
        account.deposit(1000);
        assertEquals(6000, account.getBalance());
    }

    @Test
    void testWithdrawal() throws InsufficientFundsException {
        SavingsAccount account =
                new SavingsAccount("102", "Rahul", 5000, 1000, 5);
        account.withdraw(2000);
        assertEquals(3000, account.getBalance());
    }

    @Test
    void testMinimumBalance() {
        SavingsAccount account =
                new SavingsAccount("103", "Priya", 5000, 1000, 5);

        assertThrows(InsufficientFundsException.class,
                () -> account.withdraw(4500));

        assertEquals(5000, account.getBalance());
    }

    @Test
    void testSuccessfulTransfer() throws InsufficientFundsException {
        Bank bank = new Bank();

        Account sender = new SavingsAccount("104", "Arun", 5000, 1000, 5);
        Account receiver = new CurrentAccount("105", "Kiran", 2000, 1000);

        bank.openAccount(sender);
        bank.openAccount(receiver);
        bank.transfer("104", "105", 1000);

        assertEquals(4000, sender.getBalance());
        assertEquals(3000, receiver.getBalance());
    }

    @Test
    void testFailedTransfer() {
        Bank bank = new Bank();

        Account sender = new SavingsAccount("106", "Ravi", 2000, 1000, 5);
        Account receiver = new CurrentAccount("107", "Meena", 3000, 1000);

        bank.openAccount(sender);
        bank.openAccount(receiver);

        assertThrows(InsufficientFundsException.class,
                () -> bank.transfer("106", "107", 1500));

        assertEquals(2000, sender.getBalance());
        assertEquals(3000, receiver.getBalance());
    }
}
