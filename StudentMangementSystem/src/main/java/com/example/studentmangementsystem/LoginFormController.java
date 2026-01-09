package com.example.studentmangementsystem;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LoginFormController {

    @FXML
    private ComboBox<String> userTypeComboBox;

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button loginButton;

    @FXML
    private Button createAccountButton;

    @FXML
    private void initialize() {
        // Initialize the userTypeComboBox with options
        userTypeComboBox.getItems().addAll("Student", "Admin", "Teacher");
    }

    @FXML
    private void handleLoginButtonAction() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        String userType = userTypeComboBox.getValue();

        if (username.isEmpty() || password.isEmpty() || userType == null) {
            showAlert(AlertType.ERROR, "Form Error", "Please fill in all fields.");
            return;
        }

        // Verify login credentials
        if (validateLoginCredentials(username, password, userType)) {
            // If login is successful
            try {
                switch (userType) {
                    case "Student":
                        Main.switchToStudentDashboard();
                        break;
                    case "Admin":
                        Main.switchToAdminDashboard();
                        break;
                    case "Teacher":
                        Main.switchToTeacherDashboard();
                        break;
                }
            } catch (Exception e) {
                showAlert(AlertType.ERROR, "Navigation Error", "Failed to navigate to the dashboard.");
                e.printStackTrace();
            }
        } else {
            showAlert(AlertType.ERROR, "Login Error", "Invalid username or password.");
        }
    }

    @FXML
    private void handleCreateAccountButtonAction() {
        try {
            Main.switchToCreateAccount(); // Switch to the registration scene
        } catch (Exception e) {
            showAlert(AlertType.ERROR, "Navigation Error", "Failed to navigate to the create account form.");
            e.printStackTrace();
        }
    }

    private boolean validateLoginCredentials(String username, String password, String userType) {
        String csvFile = "users.csv"; // Replace with the path to your CSV file

        try (BufferedReader reader = new BufferedReader(new FileReader(csvFile))) {
            String line;
            reader.readLine(); // Skip header line
            while ((line = reader.readLine()) != null) {
                String[] userData = line.split(",");
                if (userData.length >= 3) {
                    String savedUsername = userData[1]; // Email is considered as username here
                    String savedPassword = userData[3];
                    String savedUserType = userData[5];

                    if (username.equals(savedUsername) && password.equals(savedPassword) && userType.equals(savedUserType)) {
                        return true; // Valid credentials
                    }
                }
            }
        } catch (IOException e) {
            showAlert(AlertType.ERROR, "File Error", "Failed to read user data.");
            e.printStackTrace();
        }

        return false; // Invalid credentials
    }

    private void showAlert(AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
