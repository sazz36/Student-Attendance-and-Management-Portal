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

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class StudentProblemFormController {

    @FXML
    private TextField problemIdField;

    @FXML
    private TextField problemTitleField;

    @FXML
    private TextField creatorNameField;

    @FXML
    private TextField scIdField;

    @FXML
    private TextArea descriptionArea;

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
        String problemId = problemIdField.getText();
        String problemTitle = problemTitleField.getText();
        String creatorName = creatorNameField.getText();
        String scId = scIdField.getText();
        String description = descriptionArea.getText();

        if (validateInputs(problemId, problemTitle, creatorName, scId, description)) {
            saveToCsv(problemId, problemTitle, creatorName, scId, description);
            clearForm();
            showAlert("Success", "Problem submitted successfully.");
        } else {
            showAlert("Error", "Please fill in all fields correctly.");
        }
    }

    private void saveToCsv(String problemId, String problemTitle, String creatorName, String scId, String description) {
        try (PrintWriter writer = new PrintWriter(new FileWriter("student_problems.csv", true))) {
            writer.println(problemId + "," + problemTitle + "," + creatorName + "," + scId + "," + description);
            System.out.println("Problem data saved to CSV file.");
        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Error", "Failed to save data.");
        }
    }

    private boolean validateInputs(String problemId, String problemTitle, String creatorName, String scId, String description) {
        return !problemId.isEmpty() && !problemTitle.isEmpty() && !creatorName.isEmpty() &&
                !scId.isEmpty() && !description.isEmpty();
    }

    private void clearForm() {
        problemIdField.clear();
        problemTitleField.clear();
        creatorNameField.clear();
        scIdField.clear();
        descriptionArea.clear();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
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
