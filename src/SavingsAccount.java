public class SavingsAccount extends Account {
    
    private double interestRate;

    public SavingsAccount(String accountNumber, String ownerName, double balance, double interestRate) {
        super(accountNumber, ownerName, balance);
        this.interestRate = interestRate;
    }

    @Override
    public double calculateInterest() {
        return balance *interestRate;
    }

    @Override
    public void withdraw(double amount) { 
        if (amount <= 0 || amount > balance) {
            System.out.println("Invalid withdrawal amount.");
            return;
        }

        balance = balance - amount;
        Transaction t = new Transaction("Withdrawal", amount, balance);
        transactions.add(t);

    }

    @Override
    public String getAccountType() {
        return "Savings";
    }

    @Override
    public void displayAccountInfo() {
        super.displayAccountInfo();
        System.out.println("Interest Rate: " + interestRate);
        System.out.println("Account Type: " + getAccountType());
    }
    
}
