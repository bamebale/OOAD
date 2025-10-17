package bank.bamebankmsystem.model;

public class AccountDisplay {
    private Account account;

    public AccountDisplay(Account account) {
        this.account = account;
    }

    public String getAccountNumber() {
        return account.getAccountNumber();
    }

    public String getType() {
        return account.getType();
    }

    public String getBalance() {
        return String.format("$%.2f", account.getBalance());
    }

    public Account getAccount() {
        return account;
    }
}
