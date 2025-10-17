package bank.bamebankmsystem.model;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private String name;
    private List<Customer> customers;
    private List<Employee> employees;
    private User currentUser;

    public Bank(String name) {
        this.name = name;
        this.customers = new ArrayList<>();
        this.employees = new ArrayList<>();
        initializeDefaultUsers();
    }

    private void initializeDefaultUsers() {
        // Add default employees
        employees.add(new Employee("emp001", "password", "John Manager", "EMP001", "Operations"));
        employees.add(new Employee("emp002", "password", "Jane Supervisor", "EMP002", "Customer Service"));
        
        // Add default customers
        customers.add(new PersonalCustomer("cust001", "password", "Alice Johnson", 1, "123 Main St"));
        customers.add(new CompanyCustomer("cust002", "password", "Bob Smith", 2, "456 Business Ave", "Tech Corp", "REG123456"));
    }

    public User authenticateUser(String username, String password) {
        // Check employees first
        for (Employee employee : employees) {
            if (employee.authenticate(username, password)) {
                currentUser = employee;
                return employee;
            }
        }
        
        // Check customers
        for (Customer customer : customers) {
            if (customer.authenticate(username, password)) {
                currentUser = customer;
                return customer;
            }
        }
        
        return null;
    }

    public Customer addCustomer(String username, String password, String fullName, String address, boolean isCompany, String companyName, String registrationNumber) {
        int customerId = customers.size() + 1;
        Customer customer = isCompany 
            ? new CompanyCustomer(username, password, fullName, customerId, address, companyName, registrationNumber)
            : new PersonalCustomer(username, password, fullName, customerId, address);
        customers.add(customer);
        return customer;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public String getName() {
        return name;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void logout() {
        currentUser = null;
    }
}

