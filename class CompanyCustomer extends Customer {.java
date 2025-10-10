class CompanyCustomer extends Customer {
  constructor(customerName, customerSurname, customerId, customerAddress) {
    super(customerName, customerSurname, customerId, customerAddress);
  }

  getCustomerType() {
    return "Company";
  }
}