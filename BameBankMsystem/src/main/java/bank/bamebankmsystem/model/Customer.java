package bank.bamebankmsystem.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Customer extends User {
    protected int customerId;
    protected String customerAddress;
    protected List<Account> accounts;

    public Customer(String username, String password, String fullName, int customerId, String customerAddress) {
        super(username, password, fullName);
        this.customerId = customerId;
        this.customerAddress = customerAddress;
        this.accounts = new ArrayList<>();
    }

    public Account openAccount(String type, double balance, String branch, String employer, String companyAddress) {
        String accountNumber = "ACC" + (int)(Math.random() * 1000000);
        String openDate = java.time.LocalDate.now().toString();
        
        Account account;
        if (type.equals("Savings")) {
            account = new SavingsAccount(accountNumber, balance, branch, openDate);
        } else if (type.equals("Investment")) {
            if (balance < 500) {
                throw new IllegalArgumentException("Investment account requires minimum deposit of BWP500");
            }
            account = new InvestmentAccount(accountNumber, balance, branch, openDate);
        } else if (type.equals("Cheque")) {
            if (employer == null || employer.isEmpty() || companyAddress == null || companyAddress.isEmpty()) {
                throw new IllegalArgumentException("Cheque account requires employment details");
            }
            account = new ChequeAccount(accountNumber, balance, branch, openDate, employer, companyAddress);
        } else {
            throw new IllegalArgumentException("Invalid account type: " + type);
        }
        
        accounts.add(account);
        return account;
    }

    public boolean deposit(String accountNumber, double amount) {
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account.deposit(amount);
            }
        }
        return false;
    }

    public boolean withdraw(String accountNumber, double amount) {
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                if (account instanceof Withdraw) {
                    return ((Withdraw) account).withdraw(amount);
                }
            }
        }
        return false;
    }

    public void applyInterestToAllAccounts() {
        for (Account account : accounts) {
            if (account instanceof Interest) {
                ((Interest) account).applyInterest();
            }
        }
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public String getCustomerName() {
        return getFullName().split(" ")[0];
    }

    public String getCustomerSurname() {
        String[] names = getFullName().split(" ");
        return names.length > 1 ? names[names.length - 1] : "";
    }

    public String getCustomerType() {
        return this.getClass().getSimpleName().replace("Customer", "");
    }
}