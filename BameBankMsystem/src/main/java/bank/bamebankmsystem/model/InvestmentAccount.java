package bank.bamebankmsystem.model;

public class InvestmentAccount extends Account implements Interest, Withdraw {
    private double interestRate;

    public InvestmentAccount(String accountNumber, double balance, String branch, String openDate) {
        super(accountNumber, balance, branch, openDate);
        this.interestRate = 0.05; // 5% monthly interest rate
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

    @Override
    public String getType() {
        return "Investment";
    }
}
