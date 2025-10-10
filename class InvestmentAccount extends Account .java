class InvestmentAccount extends Account {
  constructor(accountNumber, balance, branch, openDate) {
    super(accountNumber, balance, branch, openDate);
    this.interestRate = 0.06;
  }

  withdraw(amount) {
    if (amount > 0 && amount <= this.balance * 0.5) {
      this.balance -= amount;
      return true;
    }
    return false;
  }

  applyInterest() {
    const interest = this.balance * (this.interestRate / 12);
    this.balance += interest;
    return interest;
  }

  getType() {
    return "Investment";
  }
}
