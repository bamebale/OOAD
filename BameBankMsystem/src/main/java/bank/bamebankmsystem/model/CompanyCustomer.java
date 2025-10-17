package bank.bamebankmsystem.model;

public class CompanyCustomer extends Customer {
    private String companyName;
    private String registrationNumber;

    public CompanyCustomer(String username, String password, String fullName, int customerId, String customerAddress, String companyName, String registrationNumber) {
        super(username, password, fullName, customerId, customerAddress);
        this.companyName = companyName;
        this.registrationNumber = registrationNumber;
    }

    @Override
    public String getUserType() {
        return "Customer";
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }
}
