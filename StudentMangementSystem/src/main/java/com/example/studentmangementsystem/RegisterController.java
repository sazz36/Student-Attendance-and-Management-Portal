package com.example.studentmangementsystem;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class RegisterController {

    @FXML
    private TextField nameField;

    @FXML
    private TextField emailField;

    @FXML
    private DatePicker dobPicker;

    @FXML
    private PasswordField passwordField;

    @FXML
    private PasswordField confirmPasswordField;

    @FXML
    private TextField contactField;

    @FXML
    private ComboBox<String> userTypeComboBox;

    @FXML
    private RadioButton maleRadioButton;

    @FXML
    private RadioButton femaleRadioButton;

    @FXML
    private Button registerButton;

    @FXML
    private Button BackButton;

    private static final String CSV_FILE_PATH = "users.csv"; // Relative path to the CSV file

    @FXML
    private void initialize() {
        // Initialize userTypeComboBox with options
        userTypeComboBox.getItems().addAll("Student", "Admin", "Teacher");
    }

    @FXML
    private void handleRegisterButtonAction() {
        String name = nameField.getText();
        String email = emailField.getText();
        String dob = dobPicker.getValue() != null ? dobPicker.getValue().toString() : "";
        String password = passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();
        String contact = contactField.getText();
        String userType = userTypeComboBox.getValue();
        String gender = maleRadioButton.isSelected() ? "Male" : (femaleRadioButton.isSelected() ? "Female" : "");

        if (name.isEmpty() || email.isEmpty() || dob.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() || contact.isEmpty() || userType == null || gender.isEmpty()) {
            showAlert(AlertType.ERROR, "Form Error", "Please fill in all fields.");
            return;
        }

        if (!password.equals(confirmPassword)) {
            showAlert(AlertType.ERROR, "Password Error", "Passwords do not match.");
            return;
        }

        // Save the user data to a CSV file
        saveUserDataToCSV(name, email, dob, password, contact, userType, gender);

        // Show success message
        showAlert(AlertType.INFORMATION, "Registration Success", "You have successfully registered.");

        // Navigate back to the login page
        try {
            Main.switchToLogin();
        } catch (Exception e) {
            showAlert(AlertType.ERROR, "Navigation Error", "Failed to navigate to the login page.");
            e.printStackTrace();
        }
    }

    @FXML
    private void handleBackButtonAction() {
        try {
            Main.switchToLogin();
        } catch (Exception e) {
            showAlert(AlertType.ERROR, "Navigation Error", "Failed to navigate to the login page.");
            e.printStackTrace();
        }
    }

    private void saveUserDataToCSV(String name, String email, String dob, String password, String contact, String userType, String gender) {
        File csvFile = new File(CSV_FILE_PATH);
        boolean fileExists = csvFile.exists();

        try (PrintWriter writer = new PrintWriter(new FileWriter(csvFile, true))) {
            if (!fileExists) {
                // Write headers if file does not exist
                writer.println("Name,Email,DOB,Password,Contact,UserType,Gender");
            }

            // Write user data
            writer.printf("%s,%s,%s,%s,%s,%s,%s%n", name, email, dob, password, contact, userType, gender);

        } catch (IOException e) {
            showAlert(AlertType.ERROR, "File Error", "Failed to save user data.");
            e.printStackTrace();
        }
    }

    private void showAlert(AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
