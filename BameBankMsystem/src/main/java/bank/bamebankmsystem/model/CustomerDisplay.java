package bank.bamebankmsystem.model;

public class CustomerDisplay {
    private Customer customer;

    public CustomerDisplay(Customer customer) {
        this.customer = customer;
    }

    public String getCustomerId() {
        return String.valueOf(customer.getCustomerId());
    }

    public String getFullName() {
        return customer.getFullName();
    }

    public String getCustomerType() {
        return customer.getCustomerType();
    }

    public String getAddress() {
        return customer.getCustomerAddress();
    }

    public Customer getCustomer() {
        return customer;
    }
}
