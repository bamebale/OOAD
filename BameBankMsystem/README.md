# BameBank Management System

A comprehensive JavaFX-based banking management system that implements proper OOP principles with authentication, employee and customer dashboards, and automated interest calculation.

## 🏗️ **System Architecture**

The system follows a complete **Model-View-Controller (MVC)** pattern with proper **Object-Oriented Programming** principles:

### **Authentication Flow**
1. **Login Screen** → User enters credentials
2. **Automatic User Detection** → System determines if user is Employee or Customer
3. **Dashboard Redirect** → User is taken to appropriate dashboard

### **User Types**
- **Employees**: Can register customers and create accounts
- **Customers**: Can view accounts, deposit, and withdraw funds

## 📋 **Features**

### **🔐 Authentication System**
- Secure login with username/password
- Automatic user type detection (Employee vs Customer)
- Session management with logout functionality

### **👨‍💼 Employee Dashboard**
- **Customer Registration**: Register Personal or Company customers
- **Account Creation**: Create Savings, Investment, or Cheque accounts
- **Business Rules Enforcement**:
  - No account creation without a customer
  - Cheque accounts require employment details
  - Investment accounts require minimum deposit of BWP500
- **Customer & Account Management**: View all customers and accounts

### **👤 Customer Dashboard**
- **Account Overview**: View all linked accounts
- **Deposit Operations**: Deposit funds into any account
- **Withdrawal Operations**: Withdraw from Investment and Cheque accounts only
- **Automatic Interest**: Interest applied automatically on login

## 🏛️ **Class Structure**

### **Abstract Classes**
- `User` - Base class for all users
- `Customer` - Abstract customer class
- `Account` - Abstract account class

### **Concrete Classes**
- `Employee` - Bank employees
- `PersonalCustomer` - Individual customers
- `CompanyCustomer` - Business customers
- `SavingsAccount` - Savings accounts with interest
- `InvestmentAccount` - Investment accounts with high interest
- `ChequeAccount` - Cheque accounts for withdrawals

### **Interfaces**
- `Interest` - For accounts that earn interest
- `Withdraw` - For accounts that allow withdrawals

## 💰 **Account Types & Interest Rates**

| Account Type | Interest Rate | Withdrawal | Special Requirements |
|-------------|---------------|------------|-------------------|
| **Savings** | 0.05% monthly | ❌ No | None |
| **Investment** | 5% monthly | ✅ Yes | Minimum BWP500 deposit |
| **Cheque** | No interest | ✅ Yes | Employment details required |

## 🚀 **Getting Started**

### **Default Login Credentials**

#### **Employees**
- Username: `emp001`, Password: `password` (John Manager)
- Username: `emp002`, Password: `password` (Jane Supervisor)

#### **Customers**
- Username: `cust001`, Password: `password` (Alice Johnson - Personal)
- Username: `cust002`, Password: `password` (Bob Smith - Company)

### **Running the Application**
1. Ensure Java 11+ and JavaFX are installed
2. Compile: `mvn compile`
3. Run: `mvn javafx:run`
4. Or run `Main.java` directly in your IDE

## 📁 **Project Structure**

```
src/main/java/bank/bamebankmsystem/
├── Main.java                           # Application entry point
├── controller/                         # FXML Controllers
│   ├── LoginController.java           # Login authentication
│   ├── EmployeeDashboardController.java # Employee interface
│   ├── CustomerDashboardController.java # Customer interface
│   └── HelloController.java           # Welcome screen
└── model/                             # Business Logic Models
    ├── User.java                      # Abstract user class
    ├── Employee.java                  # Employee implementation
    ├── Customer.java                  # Abstract customer class
    ├── PersonalCustomer.java          # Personal customer
    ├── CompanyCustomer.java           # Company customer
    ├── Account.java                   # Abstract account class
    ├── SavingsAccount.java            # Savings account
    ├── InvestmentAccount.java         # Investment account
    ├── ChequeAccount.java             # Cheque account
    ├── Bank.java                      # Bank management
    ├── Interest.java                  # Interest interface
    ├── Withdraw.java                  # Withdrawal interface
    ├── AccountDisplay.java            # UI display wrapper
    └── CustomerDisplay.java           # UI display wrapper

src/main/resources/bank/bamebankmsystem/
├── view/                              # FXML Views
│   ├── login-view.fxml               # Login screen
│   ├── employee-dashboard.fxml       # Employee interface
│   ├── customer-dashboard.fxml       # Customer interface
│   └── hello-view.fxml               # Welcome screen
└── styles/                            # CSS Styling
    └── login.css                      # Application styles
```

## 🔧 **OOP Principles Implemented**

### **Abstraction**
- Abstract `User`, `Customer`, and `Account` classes
- `Interest` and `Withdraw` interfaces

### **Inheritance**
- `Employee` and `Customer` extend `User`
- `PersonalCustomer` and `CompanyCustomer` extend `Customer`
- Account types extend `Account`

### **Polymorphism**
- Interface implementations (`Interest`, `Withdraw`)
- Method overriding in subclasses
- Runtime type determination for user dashboards

### **Encapsulation**
- Private fields with public getters/setters
- Protected access for inheritance
- Proper data hiding

### **Method Overloading**
- Multiple constructors with different parameters
- Flexible account creation methods

## 🎯 **Business Rules**

1. **No account without customer**: Accounts can only be created for existing customers
2. **Investment minimum**: Investment accounts require BWP500 minimum deposit
3. **Cheque requirements**: Cheque accounts need employment details
4. **Withdrawal restrictions**: Only Investment and Cheque accounts allow withdrawals
5. **Automatic interest**: Interest is applied automatically when customers log in
6. **Session management**: Users must log in to access their dashboards

## 🔄 **System Flow**

1. **Start** → Login screen appears
2. **Authentication** → User enters credentials
3. **User Detection** → System determines user type
4. **Dashboard Load** → Appropriate dashboard loads
5. **Operations** → User performs banking operations
6. **Logout** → User logs out, returns to login screen
7. **Loop** → System continues until user exits

## 🎨 **UI Features**

- **Modern JavaFX Interface**: Clean, responsive design
- **Tabbed Navigation**: Organized employee dashboard
- **Real-time Updates**: Tables update after operations
- **Status Messages**: Clear feedback for all operations
- **Error Handling**: Comprehensive error messages
- **Responsive Layout**: Adapts to different screen sizes

## 🔒 **Security Features**

- **Authentication Required**: All operations require login
- **Session Management**: Proper login/logout handling
- **Input Validation**: All user inputs are validated
- **Error Handling**: Secure error messages without sensitive data

This system demonstrates advanced Java programming concepts, proper software architecture, and real-world banking system requirements.