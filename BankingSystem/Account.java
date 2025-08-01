public class Account {
    private int accountNumber;
    private double balance;
    private Customer customer;

    
    public Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.customer = new Customer();
    }

    public Account(int accountNumber, double balance, String name, String address) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.customer = new Customer();
        customer.setCustomerDetails(name, address);
    }

    public void displayAccountDetails() {
        System.out.println("\nAccount Number: " + accountNumber);
        System.out.println("Balance: $" + balance);
        System.out.println("Customer Name: " + customer.getCustomerName());
        System.out.println("Customer Address: " + customer.getCustomerAddress());
    }

    
    @Override
    protected void finalize() throws Throwable {
        System.out.println("Account object is being destroyed.");
    }
}
