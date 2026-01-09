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

public class StudentReportController {

    @FXML
    private Button saveButton;

    @FXML
    private Button backButton;

    @FXML
    private TextField studentIdField;

    @FXML
    private TextField nameField;

    @FXML
    private TextField subjectField;

    @FXML
    private TextField facultyField;

    @FXML
    private TextField gradeField;

    @FXML
    private TextField reportersNameField;

    @FXML
    private TextArea commentsArea;

    @FXML
    private void initialize() {
        if (saveButton != null) {
            saveButton.setOnAction(event -> handleSaveAction());
        } else {
            System.err.println("saveButton is not initialized");
        }

        if (backButton != null) {
            backButton.setOnAction(event -> handleBackAction());
        } else {
            System.err.println("backButton is not initialized");
        }
    }

    private void handleSaveAction() {
        String studentId = studentIdField.getText();
        String name = nameField.getText();
        String subject = subjectField.getText();
        String faculty = facultyField.getText();
        String grade = gradeField.getText();
        String reportersName = reportersNameField.getText();
        String comments = commentsArea.getText();

        if (studentId.isEmpty() || name.isEmpty() || subject.isEmpty() || faculty.isEmpty() || grade.isEmpty() || reportersName.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please fill in all required fields.");
        } else {
            saveToCsv(studentId, name, subject, faculty, grade, reportersName, comments);
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Success", "Report saved successfully.");
        }
    }

    private void saveToCsv(String studentId, String name, String subject, String faculty, String grade, String reportersName, String comments) {
        try (PrintWriter writer = new PrintWriter(new FileWriter("student_reports.csv", true))) {
            writer.println(studentId + "," + name + "," + subject + "," + faculty + "," + grade + "," + reportersName + "," + comments);
            System.out.println("Student report data saved to CSV file.");
        } catch (IOException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to save data.");
        }
    }

    private void handleBackAction() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("StudentDashboard.fxml")); // Adjust the path to your dashboard FXML
            Parent root = loader.load();
            Stage stage = (Stage) backButton.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void clearFields() {
        studentIdField.clear();
        nameField.clear();
        subjectField.clear();
        facultyField.clear();
        gradeField.clear();
        reportersNameField.clear();
        commentsArea.clear();
    }

    private void showAlert(Alert.AlertType alertType, String title, String content) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
