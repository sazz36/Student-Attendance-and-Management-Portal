package com.example.studentmangementsystem;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class QuestionFormController {

    @FXML
    private TextField questionIdField;

    @FXML
    private TextField questionTextField;

    @FXML
    private TextArea descriptionArea;

    @FXML
    private Button submitButton;

    @FXML
    private Button backButton;

    private static final String CSV_FILE_PATH = "questions_data.csv";

    @FXML
    private void initialize() {
        submitButton.setOnAction(event -> handleSubmitButtonAction());
        backButton.setOnAction(event -> handleBackButtonAction());
    }

    private void handleSubmitButtonAction() {
        String questionId = questionIdField.getText();
        String questionText = questionTextField.getText();
        String description = descriptionArea.getText();

        if (questionId.isEmpty() || questionText.isEmpty() || description.isEmpty()) {
            showAlert("Error", "Please fill in all fields.");
            return;
        }

        List<String> data = Arrays.asList(questionId, questionText, description);

        CSVUtils.writeLine(CSV_FILE_PATH, data);

        System.out.println("Question Form Data Submitted:");
        System.out.println("Question ID: " + questionId);
        System.out.println("Question Text: " + questionText);
        System.out.println("Description: " + description);

        showAlert("Success", "Data submitted successfully.");

        clearFormFields();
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

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void clearFormFields() {
        questionIdField.clear();
        questionTextField.clear();
        descriptionArea.clear();
    }
}
