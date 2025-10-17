package bank.bamebankmsystem.model;

public class ChequeAccount extends Account implements Withdraw {
    private String employer;
    private String companyAddress;

    public ChequeAccount(String accountNumber, double balance, String branch, String openDate, String employer, String companyAddress) {
        super(accountNumber, balance, branch, openDate);
        this.employer = employer;
        this.companyAddress = companyAddress;
    }

    @Override
    public boolean withdraw(double amount) {
        if (canWithdraw(amount)) {
            this.balance -= amount;
            return true;
        }
        return false;
    }

    @Override
    public boolean canWithdraw(double amount) {
        return amount > 0 && amount <= this.balance;
    }

    public String getEmployer() {
        return employer;
    }

    public String getCompanyAddress() {
        return companyAddress;
    }

    @Override
    public String getType() {
        return "Cheque";
    }
}
