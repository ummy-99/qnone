// Withdrawing.java
public class Withdrawing {
    private String accountNumber;
    private double credit;
    private double debit;
    private String date;

    public void withdraw(SavingAccount account, double amount, String date) {
        this.accountNumber = account.getAccountNumber();
        this.date          = date;

        if (amount > account.getBalance()) {
            System.out.println("Insufficient funds! Balance: " + account.getBalance());
            return;
        }

        this.debit  = amount;
        this.credit = 0;

        double newBalance = account.getBalance() - amount;
        account.setBalance(newBalance);
        account.setDebit(amount);

        System.out.println("=== Withdrawal Successful ===");
        System.out.println("Account : " + accountNumber);
        System.out.println("Debit   : -" + debit);
        System.out.println("Balance : " + newBalance);
        System.out.println("Date    : " + date);
    }
}