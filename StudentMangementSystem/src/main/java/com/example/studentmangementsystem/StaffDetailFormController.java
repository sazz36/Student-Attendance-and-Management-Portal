package com.example.studentmangementsystem;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class StaffDetailFormController {

    @FXML
    private TextField nameField;

    @FXML
    private TextField staffIdField;

    @FXML
    private TextField emailField;

    @FXML
    private TextField phoneNumberField;

    @FXML
    private ComboBox<String> facultyComboBox;

    @FXML
    private RadioButton maleRadioButton;

    @FXML
    private RadioButton femaleRadioButton;

    @FXML
    private Button submitButton;

    @FXML
    private Button cancelButton;

    private ToggleGroup genderToggleGroup;

    private static final String CSV_FILE_PATH = "staff_data.csv"; // Path to your CSV file

    @FXML
    private void initialize() {
        genderToggleGroup = new ToggleGroup();
        maleRadioButton.setToggleGroup(genderToggleGroup);
        femaleRadioButton.setToggleGroup(genderToggleGroup);

        submitButton.setOnAction(event -> submitData());
        cancelButton.setOnAction(event -> clearForm());

        // Example faculties, you can add or load these dynamically as needed
        facultyComboBox.getItems().addAll("Science", "Arts", "Engineering", "Business");
    }

    private void submitData() {
        String name = nameField.getText();
        String staffId = staffIdField.getText();
        String email = emailField.getText();
        String phoneNumber = phoneNumberField.getText();
        String faculty = facultyComboBox.getValue();
        RadioButton selectedGender = (RadioButton) genderToggleGroup.getSelectedToggle();
        String gender = selectedGender != null ? selectedGender.getText() : null;

        // Validate inputs
        if (name.isEmpty() || staffId.isEmpty() || email.isEmpty() || phoneNumber.isEmpty() || faculty == null || gender == null) {
            showAlert("Error", "Please fill in all fields.");
            return;
        }

        if (!isValidEmail(email)) {
            showAlert("Error", "Invalid email format.");
            return;
        }

        if (!isValidPhoneNumber(phoneNumber)) {
            showAlert("Error", "Invalid phone number format.");
            return;
        }

        // Create a list with the form data
        List<String> data = Arrays.asList(name, staffId, email, phoneNumber, faculty, gender);

        // Write the data to the CSV file
        CSVUtils.writeLine(CSV_FILE_PATH, data);

        // Print confirmation
        System.out.println("Staff Details Submitted:");
        System.out.println("Name: " + name);
        System.out.println("Staff ID: " + staffId);
        System.out.println("Email: " + email);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Faculty: " + faculty);
        System.out.println("Gender: " + gender);

        showAlert("Success", "Data submitted successfully.");
        clearForm();
    }

    private void clearForm() {
        nameField.clear();
        staffIdField.clear();
        emailField.clear();
        phoneNumberField.clear();
        facultyComboBox.getSelectionModel().clearSelection();
        genderToggleGroup.selectToggle(null);
    }

    private boolean isValidEmail(String email) {
        // Simple email validation regex
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        return Pattern.matches(emailRegex, email);
    }

    private boolean isValidPhoneNumber(String phoneNumber) {
        // Simple phone number validation (example: 10 digits)
        return phoneNumber.matches("\\d{10}");
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
