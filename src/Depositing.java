// Depositing.java
public class Depositing {
    private String accountNumber;
    private double credit;
    private double debit;
    private String date;

    public void deposit(SavingAccount account, double amount, String date) {
        this.accountNumber = account.getAccountNumber();
        this.credit        = amount;
        this.debit         = 0;
        this.date          = date;

        double newBalance = account.getBalance() + amount;
        account.setBalance(newBalance);
        account.setCredit(amount);

        System.out.println("=== Deposit Successful ===");
        System.out.println("Account : " + accountNumber);
        System.out.println("Credit  : +" + credit);
        System.out.println("Balance : " + newBalance);
        System.out.println("Date    : " + date);
    }
}