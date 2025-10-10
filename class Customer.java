class Customer {
  constructor(customerName, customerSurname, customerId, customerAddress) {
    this.customerName = customerName;
    this.customerSurname = customerSurname;
    this.customerId = customerId;
    this.customerAddress = customerAddress;
    this.accounts = [];
  }

  openAccount(type, balance, branch) {
    const accountNumber = `ACC${Math.floor(Math.random() * 1000000)}`;
    const openDate = new Date().toISOString().split('T')[0];
    
    let account;
    if (type === "Savings") {
      account = new SavingsAccount(accountNumber, balance, branch, openDate);
    } else if (type === "Investment") {
      account = new InvestmentAccount(accountNumber, balance, branch, openDate);
    } else if (type === "Cheque") {
      account = new ChequeAccount(accountNumber, balance, branch, openDate, "N/A", "N/A");
    }
    
    this.accounts.push(account);
    return account;
  }

  deposit(accountNumber, amount) {
    const account = this.accounts.find(acc => acc.accountNumber === accountNumber);
    if (account) {
      return account.deposit(amount);
    }
    return false;
  }

  withdraw(accountNumber, amount) {
    const account = this.accounts.find(acc => acc.accountNumber === accountNumber);
    if (account) {
      return account.withdraw(amount);
    }
    return false;
  }

  applyInterestToAllAccounts() {
    let totalInterest = 0;
    this.accounts.forEach(account => {
      if (account.applyInterest) {
        totalInterest += account.applyInterest();
      }
    });
    return totalInterest;
  }

  getAccounts() {
    return this.accounts;
  }
}

