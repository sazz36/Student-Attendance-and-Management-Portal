package com.example.studentmangementsystem;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class StudentFormController {

    @FXML
    private TextField firstNameField;

    @FXML
    private TextField studentIdField;

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField contactField;

    @FXML
    private TextField addressField;

    @FXML
    private TextField lastNameField;

    @FXML
    private TextField emailField;

    @FXML
    private TextField facultyField;

    @FXML
    private DatePicker dobDatePicker;

    @FXML
    private RadioButton maleRadioButton;

    @FXML
    private RadioButton femaleRadioButton;

    @FXML
    private Button submitButton;

    @FXML
    private Button backButton;

    private ToggleGroup genderToggleGroup;

    private static final String CSV_FILE_PATH = "student_data.csv";

    @FXML
    private void initialize() {
        genderToggleGroup = new ToggleGroup();
        maleRadioButton.setToggleGroup(genderToggleGroup);
        femaleRadioButton.setToggleGroup(genderToggleGroup);

        submitButton.setOnAction(event -> handleSubmitButtonAction());
        backButton.setOnAction(event -> handleBackButtonAction());
    }

    private void handleSubmitButtonAction() {
        String firstName = firstNameField.getText();
        String studentId = studentIdField.getText();
        String username = usernameField.getText();
        String password = passwordField.getText();
        String contact = contactField.getText();
        String address = addressField.getText();
        String lastName = lastNameField.getText();
        String email = emailField.getText();
        String faculty = facultyField.getText();
        String dob = dobDatePicker.getValue() != null ? dobDatePicker.getValue().toString() : "";
        String gender = getSelectedGender();

        if (validateInputs(firstName, studentId, username, password, contact, address, lastName, email, faculty, dob, gender)) {
            List<String> data = Arrays.asList(firstName, studentId, username, password, contact, address, lastName, email, faculty, dob, gender);

            CSVUtils.writeLine(CSV_FILE_PATH, data);

            // Print confirmation
            System.out.println("First Name: " + firstName);
            System.out.println("Student ID: " + studentId);
            System.out.println("Username: " + username);
            System.out.println("Password: " + password);
            System.out.println("Contact: " + contact);
            System.out.println("Address: " + address);
            System.out.println("Last Name: " + lastName);
            System.out.println("Email: " + email);
            System.out.println("Faculty: " + faculty);
            System.out.println("DOB: " + dob);
            System.out.println("Gender: " + gender);

            showAlert("Success", "Successfully submitted");
            clearForm();
        } else {
            showAlert("Error", "Please fill in all fields correctly.");
        }
    }

    private void handleBackButtonAction() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("StudentDashboard.fxml")); // Adjust the path to your dashboard FXML
            Parent root = loader.load();
            Stage stage = (Stage) backButton.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private boolean validateInputs(String firstName, String studentId, String username, String password, String contact, String address, String lastName, String email, String faculty, String dob, String gender) {
        return !firstName.isEmpty() && !studentId.isEmpty() && !username.isEmpty() &&
                !password.isEmpty() && !contact.isEmpty() && !address.isEmpty() &&
                !lastName.isEmpty() && !email.isEmpty() && !faculty.isEmpty() &&
                !dob.isEmpty() && !gender.isEmpty() &&
                isValidEmail(email) && isValidContact(contact);
    }

    private String getSelectedGender() {
        RadioButton selectedGender = (RadioButton) genderToggleGroup.getSelectedToggle();
        return selectedGender != null ? selectedGender.getText() : null;
    }

    private boolean isValidEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        return Pattern.matches(emailRegex, email);
    }

    private boolean isValidContact(String contact) {
        return contact.matches("\\d{10}");
    }

    private void clearForm() {
        firstNameField.clear();
        studentIdField.clear();
        usernameField.clear();
        passwordField.clear();
        contactField.clear();
        addressField.clear();
        lastNameField.clear();
        emailField.clear();
        facultyField.clear();
        dobDatePicker.setValue(null);
        genderToggleGroup.selectToggle(null);
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
