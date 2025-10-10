// SavingsAccount
class SavingsAccount extends Account {
  constructor(accountNumber, balance, branch, openDate) {
    super(accountNumber, balance, branch, openDate);
    this.interestRate = 0.03;
  }

  applyInterest() {
    const interest = this.balance * (this.interestRate / 12);
    this.balance += interest;
    return interest;
  }

  getType() {
    return "Savings";
  }
}
