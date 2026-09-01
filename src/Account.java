import java.util.ArrayList;

public abstract class Account {

    protected String accountNumber;
    protected String ownerName;
    protected double balance;
    protected ArrayList<Transaction> transactions;

    public Account(String accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    public void deposit(double amount) {
        if(amount <= 0) {
            System.out.println ("Deposit amount must be positive.");
            return;
        }
        balance = balance + amount;
        Transaction t = new Transaction("Deposit", amount, balance);
        transactions.add(t);
        
    }

    public abstract void withdraw(double amount);
    public abstract double calculateInterest();
    public abstract String getAccountType();

    public double getBalance() {
        return balance;
    }

    public void displayAccountInfo() {
        System.out.println("Account Number:" + accountNumber);
        System.out.println("Owner Name:" + ownerName);
        System.out.println("Balance:" + balance);
    }

}