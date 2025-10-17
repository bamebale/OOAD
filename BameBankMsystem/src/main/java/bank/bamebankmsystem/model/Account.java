package bank.bamebankmsystem.model;

public abstract class Account {
    protected String accountNumber;
    protected double balance;
    protected String branch;
    protected String openDate;

    public Account(String accountNumber, double balance, String branch, String openDate) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.branch = branch;
        this.openDate = openDate;
    }

    public boolean deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            return true;
        }
        return false;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= this.balance) {
            this.balance -= amount;
            return true;
        }
        return false;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getBranch() {
        return branch;
    }

    public String getOpenDate() {
        return openDate;
    }

    public abstract String getType();
}