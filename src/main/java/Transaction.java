import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private String date;
    private String type;
    private double amount;
    private double balanceAfter;

    public Transaction(String type, double amount, double balanceAfter) {
        this.date = LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")
        );

        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    public void displayTransaction() {
        System.out.printf(
            "%-22s %-12s %-12.2f %-12.2f%n",
            date, type, amount, balanceAfter
        );
    }
}
