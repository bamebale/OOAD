// Bank
class Bank {
  constructor(name) {
    this.name = name;
    this.customers = [];
  }

  addCustomer(firstName, surname, address, isCompany) {
    const customerId = this.customers.length + 1;
    const customer = isCompany 
      ? new CompanyCustomer(firstName, surname, customerId, address)
      : new IndividualCustomer(firstName, surname, customerId, address);
    this.customers.push(customer);
    return customer;
  }

  getCustomers() {
    return this.customers;
  }
}

