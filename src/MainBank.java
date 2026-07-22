// MainBank.java
public class MainBank {
    public static void main(String[] args) {

        // Create a customer
        Customer customer = new Customer(
                "Swaum Idd", "Female", "swaum@email.com",
                "0617303031", "09-11-2004", "CUST001"
        );
        customer.displayCustomer();
        System.out.println();

        // Open a saving account
        SavingAccount account = new SavingAccount(
                "CUST001", "ACC-1001", 500.00, "2024-01-10"
        );
        account.displayAccount();
        System.out.println();

        // Deposit money
        Depositing deposit = new Depositing();
        deposit.deposit(account, 300.00, "2024-01-15");
        System.out.println();

        // Withdraw money
        Withdrawing withdraw = new Withdrawing();
        withdraw.withdraw(account, 150.00, "2024-01-20");
        System.out.println();

        // Check balance
        Balance bal = new Balance();
        bal.checkBalance(account, "2024-01-20");
    }
}