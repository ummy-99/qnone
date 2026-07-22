// Customer.java
public class Customer {
    private String fullName;
    private String sex;
    private String email;
    private String phone;
    private String dateOfBirth;
    private String customerId;

    public Customer(String fullName, String sex, String email,
                    String phone, String dateOfBirth, String customerId) {
        this.fullName = fullName;
        this.sex = sex;
        this.email = email;
        this.phone = phone;
        this.dateOfBirth = dateOfBirth;
        this.customerId = customerId;
    }

    // Getters
    public String getFullName()    { return fullName; }
    public String getSex()         { return sex; }
    public String getEmail()       { return email; }
    public String getPhone()       { return phone; }
    public String getDateOfBirth() { return dateOfBirth; }
    public String getCustomerId()  { return customerId; }

    public void displayCustomer() {
        System.out.println("=== Customer Details ===");
        System.out.println("Name    : " + fullName);
        System.out.println("Sex     : " + sex);
        System.out.println("Email   : " + email);
        System.out.println("Phone   : " + phone);
        System.out.println("DOB     : " + dateOfBirth);
        System.out.println("Cust ID : " + customerId);
    }
}