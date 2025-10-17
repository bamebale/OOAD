package bank.bamebankmsystem.model;

public class SavingsAccount extends Account implements Interest {
    private double interestRate;

    public SavingsAccount(String accountNumber, double balance, String branch, String openDate) {
        super(accountNumber, balance, branch, openDate);
        this.interestRate = 0.0005; // 0.05% monthly interest rate
    }

    @Override
    public double applyInterest() {
        double interest = this.balance * this.interestRate;
        this.balance += interest;
        return interest;
    }

    @Override
    public double getInterestRate() {
        return interestRate;
    }

    @Override
    public String getType() {
        return "Savings";
    }
}
