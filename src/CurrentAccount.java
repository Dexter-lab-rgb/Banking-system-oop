public class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, String ownerName, double balance, double overdraftLimit) {
        super(accountNumber, ownerName, balance);
        this.overdraftLimit = overdraftLimit;
    }
    
    @Override
    public double calculateInterest() {
        return 0;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0 || (balance - amount) < -overdraftLimit) {
            System.out.println("Invalid Withdrawal amount or withdarwal above overdraft limit");
            return;
        }

        balance = balance - amount;
        Transaction t = new Transaction("Withdrawal", amount, balance);
        transactions.add(t);
    }

    @Override
    public String getAccountType() {
        return "Current";
    }

    @Override
    public void displayAccountInfo() {
        super.displayAccountInfo();
        System.out.println("Overdraft Limit:" + overdraftLimit);
        System.out.println("Account Type:" + getAccountType());
    }
}