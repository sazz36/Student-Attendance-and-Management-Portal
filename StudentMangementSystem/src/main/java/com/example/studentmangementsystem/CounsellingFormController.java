package com.example.studentmangementsystem;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class CounsellingFormController {

    @FXML
    private TextField nameField;

    @FXML
    private TextField emailField;

    @FXML
    private TextField phoneNumberField;

    @FXML
    private TextField counsellorNameField;

    @FXML
    private TextField ageField;

    @FXML
    private RadioButton maleRadioButton;

    @FXML
    private RadioButton femaleRadioButton;

    @FXML
    private TextArea problemDescriptionArea;

    @FXML
    private Button sendButton;

    @FXML
    private Button backButton;

    private static final String CSV_FILE_PATH = "counselling_data.csv";

    @FXML
    private void initialize() {
        sendButton.setOnAction(event -> handleSendButtonAction());
        backButton.setOnAction(event -> handleBackButtonAction());
    }

    private void handleSendButtonAction() {
        String name = nameField.getText();
        String email = emailField.getText();
        String phoneNumber = phoneNumberField.getText();
        String counsellorName = counsellorNameField.getText();
        String age = ageField.getText();
        String problemDescription = problemDescriptionArea.getText();
        String gender = maleRadioButton.isSelected() ? "Male" : femaleRadioButton.isSelected() ? "Female" : "";

        if (validateInputs(name, email, phoneNumber, counsellorName, age, problemDescription, gender)) {
            List<String> data = Arrays.asList(name, email, phoneNumber, counsellorName, age, gender, problemDescription);

            CSVUtils.writeLine(CSV_FILE_PATH, data);

            System.out.println("Counselling Data Sent:");
            System.out.println("Name: " + name);
            System.out.println("Email: " + email);
            System.out.println("Phone Number: " + phoneNumber);
            System.out.println("Counsellor Name: " + counsellorName);
            System.out.println("Age: " + age);
            System.out.println("Gender: " + gender);
            System.out.println("Problem Description: " + problemDescription);
        } else {
            System.out.println("Please fill in all fields correctly.");
        }
    }

    private boolean validateInputs(String name, String email, String phoneNumber, String counsellorName, String age, String problemDescription, String gender) {
        return !name.isEmpty() && !email.isEmpty() && !phoneNumber.isEmpty() && !counsellorName.isEmpty() &&
                !age.isEmpty() && !problemDescription.isEmpty() && !gender.isEmpty();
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
}
