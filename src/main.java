import java.util.ArrayList;

public static void main (String [] arg) {
    SavingsAccount ruby = new SavingsAccount("SA001", "Ruby Johnson", 100000, 0.05);
    CurrentAccount agbor = new CurrentAccount("CA001", "Brian Agbor", 50000, 20000);
    
    ruby.deposit(20000);
    ruby.withdraw(15000);
    agbor.deposit(10000);
    agbor.withdraw(60000);

    ruby.displayAccountInfo();
    agbor.displayAccountInfo();

    ArrayList<Account> allAccounts = new ArrayList<>();
    allAccounts.add(ruby);
    allAccounts.add(agbor);

    for (Account acc : allAccounts) {
    acc.displayAccountInfo();
    System.out.println("Interest: " + acc.calculateInterest());
}

}
