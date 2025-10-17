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
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class CustomerDashboardController implements Initializable {
    @FXML private Label welcomeLabel;
    @FXML private Label statusLabel;
    @FXML private TableView<AccountDisplay> accountTable;
    @FXML private TextField depositAmountField;
    @FXML private TextField withdrawAmountField;
    @FXML private ComboBox<Account> depositAccountCombo;
    @FXML private ComboBox<Account> withdrawAccountCombo;
    
    // Account Creation Fields
    @FXML private ComboBox<String> accountTypeCombo;
    @FXML private TextField initialBalanceField;
    @FXML private TextField employerField;
    @FXML private TextField companyAddressField;
    @FXML private HBox chequeFieldsBox;

    private Bank bank;
    private Customer currentCustomer;

    public void setBank(Bank bank) {
        this.bank = bank;
        this.currentCustomer = (Customer) bank.getCurrentUser();
        loadData();
    }
    
    private void loadData() {
        loadCustomerData();
        loadAccounts();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setupAccountTable();
        setupAccountTypeCombo();
    }

    private void setupAccountTable() {
        TableColumn<AccountDisplay, String> accountNumberCol = new TableColumn<>("Account Number");
        accountNumberCol.setCellValueFactory(new PropertyValueFactory<>("accountNumber"));
        
        TableColumn<AccountDisplay, String> accountTypeCol = new TableColumn<>("Type");
        accountTypeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
        
        TableColumn<AccountDisplay, String> accountBalanceCol = new TableColumn<>("Balance");
        accountBalanceCol.setCellValueFactory(new PropertyValueFactory<>("balance"));
        
        accountTable.getColumns().addAll(accountNumberCol, accountTypeCol, accountBalanceCol);
    }

    private void setupAccountTypeCombo() {
        accountTypeCombo.getItems().addAll("Savings", "Investment", "Cheque");
        accountTypeCombo.setValue("Savings");
        initialBalanceField.setText("1000");
        
        // Show/hide cheque fields based on account type selection
        accountTypeCombo.setOnAction(e -> toggleChequeFields());
        toggleChequeFields();
    }
    
    private void toggleChequeFields() {
        String selectedType = accountTypeCombo.getValue();
        boolean isCheque = "Cheque".equals(selectedType);
        chequeFieldsBox.setVisible(isCheque);
        chequeFieldsBox.setManaged(isCheque);
    }

    private void loadCustomerData() {
        if (currentCustomer != null) {
            welcomeLabel.setText("Welcome, " + currentCustomer.getFullName() + "!");
        }
    }

    private void loadAccounts() {
        if (currentCustomer == null) return;
        
        ObservableList<AccountDisplay> accounts = FXCollections.observableArrayList();
        for (Account account : currentCustomer.getAccounts()) {
            accounts.add(new AccountDisplay(account));
        }
        accountTable.setItems(accounts);
        
        // Clear and update combo boxes to prevent duplicates
        depositAccountCombo.getItems().clear();
        withdrawAccountCombo.getItems().clear();
        
        // Set up account combo boxes to display account information
        depositAccountCombo.setCellFactory(param -> new ListCell<Account>() {
            @Override
            protected void updateItem(Account account, boolean empty) {
                super.updateItem(account, empty);
                if (empty || account == null) {
                    setText(null);
                } else {
                    setText(account.getAccountNumber() + " - " + account.getType() + " (BWP" + String.format("%.2f", account.getBalance()) + ")");
                }
            }
        });
        
        depositAccountCombo.setButtonCell(new ListCell<Account>() {
            @Override
            protected void updateItem(Account account, boolean empty) {
                super.updateItem(account, empty);
                if (empty || account == null) {
                    setText(null);
                } else {
                    setText(account.getAccountNumber() + " - " + account.getType() + " (BWP" + String.format("%.2f", account.getBalance()) + ")");
                }
            }
        });
        
        withdrawAccountCombo.setCellFactory(param -> new ListCell<Account>() {
            @Override
            protected void updateItem(Account account, boolean empty) {
                super.updateItem(account, empty);
                if (empty || account == null) {
                    setText(null);
                } else {
                    setText(account.getAccountNumber() + " - " + account.getType() + " (BWP" + String.format("%.2f", account.getBalance()) + ")");
                }
            }
        });
        
        withdrawAccountCombo.setButtonCell(new ListCell<Account>() {
            @Override
            protected void updateItem(Account account, boolean empty) {
                super.updateItem(account, empty);
                if (empty || account == null) {
                    setText(null);
                } else {
                    setText(account.getAccountNumber() + " - " + account.getType() + " (BWP" + String.format("%.2f", account.getBalance()) + ")");
                }
            }
        });
        
        for (Account account : currentCustomer.getAccounts()) {
            depositAccountCombo.getItems().add(account);
            // Only Investment and Cheque accounts can withdraw
            if (account instanceof Withdraw) {
                withdrawAccountCombo.getItems().add(account);
            }
        }
    }

    @FXML
    private void deposit(ActionEvent event) {
        Account selectedAccount = depositAccountCombo.getSelectionModel().getSelectedItem();
        if (selectedAccount == null) {
            showAlert("Error", "Please select an account for deposit", Alert.AlertType.ERROR);
            return;
        }

        try {
            double amount = Double.parseDouble(depositAmountField.getText());
            if (amount <= 0) {
                showAlert("Error", "Deposit amount must be positive", Alert.AlertType.ERROR);
                return;
            }

            boolean success = currentCustomer.deposit(selectedAccount.getAccountNumber(), amount);
            if (success) {
                loadAccounts();
                showAlert("Success", "Deposit successful!", Alert.AlertType.INFORMATION);
                setStatus("Deposited BWP" + amount + " to " + selectedAccount.getAccountNumber());
                depositAmountField.clear();
            } else {
                showAlert("Error", "Deposit failed", Alert.AlertType.ERROR);
            }
        } catch (NumberFormatException e) {
            showAlert("Error", "Invalid amount", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void withdraw(ActionEvent event) {
        Account selectedAccount = withdrawAccountCombo.getSelectionModel().getSelectedItem();
        if (selectedAccount == null) {
            showAlert("Error", "Please select an account for withdrawal", Alert.AlertType.ERROR);
            return;
        }

        try {
            double amount = Double.parseDouble(withdrawAmountField.getText());
            if (amount <= 0) {
                showAlert("Error", "Withdrawal amount must be positive", Alert.AlertType.ERROR);
                return;
            }

            boolean success = currentCustomer.withdraw(selectedAccount.getAccountNumber(), amount);
            if (success) {
                loadAccounts();
                showAlert("Success", "Withdrawal successful!", Alert.AlertType.INFORMATION);
                setStatus("Withdrew BWP" + amount + " from " + selectedAccount.getAccountNumber());
                withdrawAmountField.clear();
            } else {
                showAlert("Error", "Withdrawal failed. Check your balance.", Alert.AlertType.ERROR);
            }
        } catch (NumberFormatException e) {
            showAlert("Error", "Invalid amount", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void createAccount(ActionEvent event) {
        try {
            String type = accountTypeCombo.getValue();
            double balance = Double.parseDouble(initialBalanceField.getText());
            String employer = employerField.getText().trim();
            String companyAddress = companyAddressField.getText().trim();

            if (balance < 0) {
                showAlert("Error", "Balance cannot be negative", Alert.AlertType.ERROR);
                return;
            }

            // Only require employer details for Cheque accounts
            if ("Cheque".equals(type) && (employer.isEmpty() || companyAddress.isEmpty())) {
                showAlert("Error", "Employer and Company Address are required for Cheque accounts", Alert.AlertType.ERROR);
                return;
            }

            currentCustomer.openAccount(type, balance, "Main Branch", employer, companyAddress);
            loadAccounts();
            showAlert("Success", type + " account created successfully!", Alert.AlertType.INFORMATION);
            setStatus(type + " account created with balance BWP" + balance);
            
            // Clear fields
            initialBalanceField.setText("1000");
            employerField.clear();
            companyAddressField.clear();
        } catch (NumberFormatException e) {
            showAlert("Error", "Invalid balance amount", Alert.AlertType.ERROR);
        } catch (IllegalArgumentException e) {
            showAlert("Error", e.getMessage(), Alert.AlertType.ERROR);
        }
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
