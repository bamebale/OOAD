package bank.bamebankmsystem.controller;

import bank.bamebankmsystem.model.Bank;
import bank.bamebankmsystem.model.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label messageLabel;

    private Bank bank;

    @FXML
    public void initialize() {
        bank = new Bank("BameBank");
    }

    @FXML
    protected void onLogin(ActionEvent event) {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            messageLabel.setText("Please enter username and password.");
            messageLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        User user = bank.authenticateUser(username, password);
        if (user != null) {
            try {
                navigateToDashboard(user);
            } catch (IOException e) {
                messageLabel.setText("Error loading dashboard: " + e.getMessage());
                messageLabel.setStyle("-fx-text-fill: red;");
            }
        } else {
            messageLabel.setText("Invalid username or password.");
            messageLabel.setStyle("-fx-text-fill: red;");
        }
    }

    private void navigateToDashboard(User user) throws IOException {
        Stage stage = (Stage) usernameField.getScene().getWindow();
        FXMLLoader loader;
        
        if (user.getUserType().equals("Employee")) {
            loader = new FXMLLoader(getClass().getResource("/bank/bamebankmsystem/view/employee-dashboard.fxml"));
            EmployeeDashboardController controller = new EmployeeDashboardController();
            loader.setController(controller);
            Scene scene = new Scene(loader.load(), 1200, 700);
            controller.setBank(bank);
            stage.setScene(scene);
            stage.setTitle("BameBank - Employee Dashboard");
        } else {
            loader = new FXMLLoader(getClass().getResource("/bank/bamebankmsystem/view/customer-dashboard.fxml"));
            CustomerDashboardController controller = new CustomerDashboardController();
            loader.setController(controller);
            Scene scene = new Scene(loader.load(), 1200, 700);
            controller.setBank(bank);
            stage.setScene(scene);
            stage.setTitle("BameBank - Customer Dashboard");
        }
    }
}
