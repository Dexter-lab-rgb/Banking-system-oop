import java.time.LocalDateTime;

public class Transaction {

    private String type;
    private double amount;
    private double balanceAfter;
    private LocalDateTime date;

    public Transaction(String type, double amount, double balance) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balance;
        this.date = LocalDateTime.now();

    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public double getBalanceAfter() {
        return balanceAfter;
    }
    public LocalDateTime getDate() {
        return date;
    }
    
}
