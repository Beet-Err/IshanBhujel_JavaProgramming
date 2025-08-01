public class Customer {
    private String name;
    private String address;

    public void setCustomerDetails(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getCustomerName() {
        return name;
    }

    public String getCustomerAddress() {
        return address;
    }
}
