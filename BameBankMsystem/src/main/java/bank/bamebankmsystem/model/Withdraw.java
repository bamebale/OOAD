package bank.bamebankmsystem.model;

public interface Withdraw {
    boolean withdraw(double amount);
    boolean canWithdraw(double amount);
}
