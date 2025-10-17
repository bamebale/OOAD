package bank.bamebankmsystem.model;

public class Employee extends User {
    private String employeeId;
    private String department;

    public Employee(String username, String password, String fullName, String employeeId, String department) {
        super(username, password, fullName);
        this.employeeId = employeeId;
        this.department = department;
    }

    @Override
    public String getUserType() {
        return "Employee";
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getDepartment() {
        return department;
    }
}
