// ChequeAccount
class ChequeAccount extends Account {
  constructor(accountNumber, balance, branch, openDate, employer, companyAddress) {
    super(accountNumber, balance, branch, openDate);
    this.employer = employer;
    this.companyAddress = companyAddress;
  }

  getEmployer() {
    return this.employer;
  }

  getCompanyAddress() {
    return this.companyAddress;
  }

  getType() {
    return "Cheque";
  }
}
