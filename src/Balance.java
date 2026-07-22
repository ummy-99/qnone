// Balance.java
public class Balance {
    private String accountNumber;
    private double balance;
    private String date;

    public void checkBalance(SavingAccount account, String date) {
        this.accountNumber = account.getAccountNumber();
        this.balance       = account.getBalance();
        this.date          = date;

        System.out.println("=== Balance Enquiry ===");
        System.out.println("Account : " + accountNumber);
        System.out.println("Balance : " + balance);
        System.out.println("Date    : " + date);
    }
}