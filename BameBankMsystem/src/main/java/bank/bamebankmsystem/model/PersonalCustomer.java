package bank.bamebankmsystem.model;

public class PersonalCustomer extends Customer {
    public PersonalCustomer(String username, String password, String fullName, int customerId, String customerAddress) {
        super(username, password, fullName, customerId, customerAddress);
    }

    @Override
    public String getUserType() {
        return "Customer";
    }
}
