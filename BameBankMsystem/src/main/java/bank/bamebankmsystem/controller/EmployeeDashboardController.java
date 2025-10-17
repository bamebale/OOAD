package bank.bamebankmsystem.controller;

import bank.bamebankmsystem.model.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.ListCell;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class EmployeeDashboardController implements Initializable {
    @FXML private Label welcomeLabel;
    @FXML private Label statusLabel;
    
    // Customer Registration
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private TextField fullNameField;
    @FXML private TextField addressField;
    @FXML private CheckBox companyCheckBox;
    @FXML private TextField companyNameField;
    @FXML private TextField registrationNumberField;
    
    // Account Creation
    @FXML private ComboBox<Customer> customerCombo;
    @FXML private ComboBox<String> accountTypeCombo;
    @FXML private TextField initialBalanceField;
    @FXML private TextField employerField;
    @FXML private TextField companyAddressField;
    
    // Customer List
    @FXML private TableView<CustomerDisplay> customerTable;
    @FXML private TableView<AccountDisplay> accountTable;
    
    // Interest Application
    @FXML private ComboBox<Customer> interestCustomerCombo;

    private Bank bank;

    public void setBank(Bank bank) {
        this.bank = bank;
        loadData();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setupTables();
        setupComboBoxes();
        
        // Show/hide company fields based on checkbox
        companyCheckBox.setOnAction(_ -> toggleCompanyFields());
        toggleCompanyFields();
    }

    private void setupTables() {
        // Customer Table
        TableColumn<CustomerDisplay, String> customerIdCol = new TableColumn<>("ID");
        customerIdCol.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        
        TableColumn<CustomerDisplay, String> customerNameCol = new TableColumn<>("Name");
        customerNameCol.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        
        TableColumn<CustomerDisplay, String> customerTypeCol = new TableColumn<>("Type");
        customerTypeCol.setCellValueFactory(new PropertyValueFactory<>("customerType"));
        
        TableColumn<CustomerDisplay, String> customerAddressCol = new TableColumn<>("Address");
        customerAddressCol.setCellValueFactory(new PropertyValueFactory<>("address"));
        
        customerTable.getColumns().addAll(customerIdCol, customerNameCol, customerTypeCol, customerAddressCol);

        // Account Table
        TableColumn<AccountDisplay, String> accountNumberCol = new TableColumn<>("Account Number");
        accountNumberCol.setCellValueFactory(new PropertyValueFactory<>("accountNumber"));
        
        TableColumn<AccountDisplay, String> accountTypeCol = new TableColumn<>("Type");
        accountTypeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
        
        TableColumn<AccountDisplay, String> accountBalanceCol = new TableColumn<>("Balance");
        accountBalanceCol.setCellValueFactory(new PropertyValueFactory<>("balance"));
        
        accountTable.getColumns().addAll(accountNumberCol, accountTypeCol, accountBalanceCol);
    }

    private void setupComboBoxes() {
        accountTypeCombo.getItems().addAll("Savings", "Investment", "Cheque");
        accountTypeCombo.setValue("Savings");
        initialBalanceField.setText("1000");
        
        // Set up customer combo box to display names
        customerCombo.setCellFactory(param -> new ListCell<Customer>() {
            @Override
            protected void updateItem(Customer customer, boolean empty) {
                super.updateItem(customer, empty);
                if (empty || customer == null) {
                    setText(null);
                } else {
                    setText(customer.getFullName() + " (" + customer.getCustomerType() + ")");
                }
            }
        });
        
        customerCombo.setButtonCell(new ListCell<Customer>() {
            @Override
            protected void updateItem(Customer customer, boolean empty) {
                super.updateItem(customer, empty);
                if (empty || customer == null) {
                    setText(null);
                } else {
                    setText(customer.getFullName() + " (" + customer.getCustomerType() + ")");
                }
            }
        });
        
        // Set up interest customer combo box to display names
        interestCustomerCombo.setCellFactory(param -> new ListCell<Customer>() {
            @Override
            protected void updateItem(Customer customer, boolean empty) {
                super.updateItem(customer, empty);
                if (empty || customer == null) {
                    setText(null);
                } else {
                    setText(customer.getFullName() + " (" + customer.getCustomerType() + ")");
                }
            }
        });
        
        interestCustomerCombo.setButtonCell(new ListCell<Customer>() {
            @Override
            protected void updateItem(Customer customer, boolean empty) {
                super.updateItem(customer, empty);
                if (empty || customer == null) {
                    setText(null);
                } else {
                    setText(customer.getFullName() + " (" + customer.getCustomerType() + ")");
                }
            }
        });
    }

    private void loadData() {
        User currentUser = bank.getCurrentUser();
        if (currentUser != null) {
            welcomeLabel.setText("Welcome, " + currentUser.getFullName() + " (" + currentUser.getUserType() + ")");
        }
        
        loadCustomers();
        loadAccounts();
    }

    private void loadCustomers() {
        ObservableList<CustomerDisplay> customers = FXCollections.observableArrayList();
        for (Customer customer : bank.getCustomers()) {
            customers.add(new CustomerDisplay(customer));
        }
        customerTable.setItems(customers);
        
        // Update customer combo box
        customerCombo.getItems().clear();
        customerCombo.getItems().addAll(bank.getCustomers());
        
        // Update interest customer combo box
        interestCustomerCombo.getItems().clear();
        interestCustomerCombo.getItems().addAll(bank.getCustomers());
    }

    private void loadAccounts() {
        ObservableList<AccountDisplay> accounts = FXCollections.observableArrayList();
        for (Customer customer : bank.getCustomers()) {
            for (Account account : customer.getAccounts()) {
                accounts.add(new AccountDisplay(account));
            }
        }
        accountTable.setItems(accounts);
    }

    private void toggleCompanyFields() {
        boolean isCompany = companyCheckBox.isSelected();
        companyNameField.setVisible(isCompany);
        companyNameField.setManaged(isCompany);
        registrationNumberField.setVisible(isCompany);
        registrationNumberField.setManaged(isCompany);
    }

    @FXML
    private void registerCustomer(ActionEvent event) {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();
        String fullName = fullNameField.getText().trim();
        String address = addressField.getText().trim();
        boolean isCompany = companyCheckBox.isSelected();
        String companyName = companyNameField.getText().trim();
        String registrationNumber = registrationNumberField.getText().trim();

        if (username.isEmpty() || password.isEmpty() || fullName.isEmpty() || address.isEmpty()) {
            showAlert("Error", "Please fill in all required fields", Alert.AlertType.ERROR);
            return;
        }

        if (isCompany && (companyName.isEmpty() || registrationNumber.isEmpty())) {
            showAlert("Error", "Company name and registration number are required for company customers", Alert.AlertType.ERROR);
            return;
        }

        try {
            Customer customer = bank.addCustomer(username, password, fullName, address, isCompany, companyName, registrationNumber);
            loadCustomers();
            clearCustomerFields();
            showAlert("Success", "Customer registered successfully!", Alert.AlertType.INFORMATION);
            setStatus("Customer " + fullName + " registered");
        } catch (Exception e) {
            showAlert("Error", "Failed to register customer: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void createAccount(ActionEvent event) {
        Customer selectedCustomer = customerCombo.getSelectionModel().getSelectedItem();
        if (selectedCustomer == null) {
            showAlert("Error", "Please select a customer", Alert.AlertType.ERROR);
            return;
        }

        try {
            String type = accountTypeCombo.getValue();
            double balance = Double.parseDouble(initialBalanceField.getText());
            String employer = employerField.getText().trim();
            String companyAddress = companyAddressField.getText().trim();

            if (balance < 0) {
                showAlert("Error", "Balance cannot be negative", Alert.AlertType.ERROR);
                return;
            }

            selectedCustomer.openAccount(type, balance, "Main Branch", employer, companyAddress);
            loadAccounts();
            showAlert("Success", type + " account created successfully!", Alert.AlertType.INFORMATION);
            setStatus(type + " account created for " + selectedCustomer.getFullName());
        } catch (NumberFormatException e) {
            showAlert("Error", "Invalid balance amount", Alert.AlertType.ERROR);
        } catch (IllegalArgumentException e) {
            showAlert("Error", e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void applyInterestToCustomer(ActionEvent event) {
        Customer selectedCustomer = interestCustomerCombo.getSelectionModel().getSelectedItem();
        if (selectedCustomer == null) {
            showAlert("Error", "Please select a customer", Alert.AlertType.ERROR);
            return;
        }

        selectedCustomer.applyInterestToAllAccounts();
        loadAccounts();
        showAlert("Success", "Interest applied to " + selectedCustomer.getFullName() + "'s accounts!", Alert.AlertType.INFORMATION);
        setStatus("Interest applied to " + selectedCustomer.getFullName() + "'s accounts");
    }

    @FXML
    private void applyInterestToAll(ActionEvent event) {
        int customersProcessed = 0;
        for (Customer customer : bank.getCustomers()) {
            customer.applyInterestToAllAccounts();
            customersProcessed++;
        }
        
        loadAccounts();
        showAlert("Success", "Interest applied to all " + customersProcessed + " customers' accounts!", Alert.AlertType.INFORMATION);
        setStatus("Interest applied to all customers' accounts");
    }

    @FXML
    private void logout(ActionEvent event) {
        try {
            bank.logout();
            Stage stage = (Stage) welcomeLabel.getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/bank/bamebankmsystem/view/login-view.fxml"));
            Scene scene = new Scene(loader.load(), 600, 400);
            stage.setScene(scene);
            stage.setTitle("BameBank - Login");
        } catch (IOException e) {
            showAlert("Error", "Failed to logout: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    private void clearCustomerFields() {
        usernameField.clear();
        passwordField.clear();
        fullNameField.clear();
        addressField.clear();
        companyCheckBox.setSelected(false);
        companyNameField.clear();
        registrationNumberField.clear();
    }

    private void showAlert(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private void setStatus(String message) {
        statusLabel.setText(message);
    }
}
