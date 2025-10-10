class Account {
  constructor(accountNumber, balance, branch, openDate) {
    this.accountNumber = accountNumber;
    this.balance = balance;
    this.branch = branch;
    this.openDate = openDate;
  }

  deposit(amount) {
    if (amount > 0) {
      this.balance += amount;
      return true;
    }
    return false;
  }

  withdraw(amount) {
    if (amount > 0 && amount <= this.balance) {
      this.balance -= amount;
      return true;
    }
    return false;
  }

  getBalance() {
    return this.balance;
  }

  getAccountNumber() {
    return this.accountNumber;
  }
}
