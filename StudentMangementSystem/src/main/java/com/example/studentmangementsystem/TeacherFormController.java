package com.example.studentmangementsystem;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class TeacherFormController {

    @FXML
    private TextField fullNameField;

    @FXML
    private TextField addressField;

    @FXML
    private TextField emailField;

    @FXML
    private DatePicker dobPicker;

    @FXML
    private TextField contactField;

    @FXML
    private TextField qualificationField;

    @FXML
    private Button submitButton;

    @FXML
    private Button backButton;

    @FXML
    private void initialize() {
        submitButton.setOnAction(event -> handleSubmitButtonAction());
        backButton.setOnAction(event -> handleBackButtonAction());
    }

    private void handleSubmitButtonAction() {
        String fullName = fullNameField.getText();
        String address = addressField.getText();
        String email = emailField.getText();
        String dob = dobPicker.getValue() != null ? dobPicker.getValue().toString() : "";
        String contact = contactField.getText();
        String qualification = qualificationField.getText();

        if (validateInputs(fullName, address, email, dob, contact, qualification)) {
            saveToCsv(fullName, address, email, dob, contact, qualification);
            clearFields();
        } else {
            showAlert("Error", "Please fill in all fields correctly.");
        }
    }

    private void saveToCsv(String fullName, String address, String email, String dob, String contact, String qualification) {
        try (PrintWriter writer = new PrintWriter(new FileWriter("teachers.csv", true))) {
            writer.println(fullName + "," + address + "," + email + "," + dob + "," + contact + "," + qualification);
            System.out.println("Teacher data saved to CSV file.");
        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Error", "Failed to save data.");
        }
    }

    private void handleBackButtonAction() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("TeacherDashboard.fxml")); // Adjust the path to your dashboard FXML
            Parent root = loader.load();
            Stage stage = (Stage) backButton.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private boolean validateInputs(String fullName, String address, String email, String dob, String contact, String qualification) {
        return !fullName.isEmpty() && !address.isEmpty() && isValidEmail(email) &&
                !dob.isEmpty() && !contact.isEmpty() && !qualification.isEmpty();
    }

    private boolean isValidEmail(String email) {
        return email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
    }

    private void clearFields() {
        fullNameField.clear();
        addressField.clear();
        emailField.clear();
        dobPicker.setValue(null);
        contactField.clear();
        qualificationField.clear();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
