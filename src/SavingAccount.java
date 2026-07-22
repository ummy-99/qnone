// SavingAccount.java
public class SavingAccount {
    private String customerId;
    private String accountNumber;
    private double credit;
    private double debit;
    private double balance;
    private String date;

    public SavingAccount(String customerId, String accountNumber,
                         double initialDeposit, String date) {
        this.customerId    = customerId;
        this.accountNumber = accountNumber;
        this.credit        = initialDeposit;
        this.debit         = 0;
        this.balance       = initialDeposit;
        this.date          = date;
    }

    // Getters
    public String getAccountNumber() { return accountNumber; }
    public double getBalance()       { return balance; }

    public void displayAccount() {
        System.out.println("=== Saving Account ===");
        System.out.println("Customer ID    : " + customerId);
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Credit         : " + credit);
        System.out.println("Debit          : " + debit);
        System.out.println("Balance        : " + balance);
        System.out.println("Date Opened    : " + date);
    }

    // Allow Deposit and Withdrawal to update balance
    public void setBalance(double balance) { this.balance = balance; }
    public void setDebit(double debit)     { this.debit = debit; }
    public void setCredit(double credit)   { this.credit = credit; }
}