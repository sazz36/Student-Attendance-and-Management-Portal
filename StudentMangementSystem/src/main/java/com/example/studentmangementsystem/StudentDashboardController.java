package com.example.studentmangementsystem;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class StudentDashboardController {

    private static final Logger LOGGER = Logger.getLogger(StudentDashboardController.class.getName());

    @FXML
    private Button counsellingButton;

    @FXML
    private Button libraryButton;

    @FXML
    private Button studentReportButton;

    @FXML
    private Button studentFormButton;

    @FXML
    private Button questionFormButton;

    @FXML
    private Button studentProblemFormButton;

    @FXML
    private Label numberOfStudentsLabel;

    @FXML
    private Label facultiesLabel;

    @FXML
    private Button logoutButton;

    @FXML
    private void initialize() {
        // Set button actions
        counsellingButton.setOnAction(event -> loadScene("CounsellingForm.fxml"));
        libraryButton.setOnAction(event -> loadScene("LibraryForm.fxml"));
        studentReportButton.setOnAction(event -> loadScene("StudentReport.fxml"));
        studentFormButton.setOnAction(event -> loadScene("StudentForm.fxml"));
        questionFormButton.setOnAction(event -> loadScene("QuestionForm.fxml"));
        studentProblemFormButton.setOnAction(event -> loadScene("StudentProblemForm.fxml"));

        // Initialize labels with dynamic data if necessary
        numberOfStudentsLabel.setText("44"); // Example data
        facultiesLabel.setText("4"); // Example data
    }

    private void loadScene(String fxmlFileName) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFileName));
            Parent root = loader.load();
            Stage stage = (Stage) studentFormButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Student Management System");
            stage.show();
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Failed to load FXML scene: " + fxmlFileName, e);
        }
    }
    @FXML
    private void handleLogoutButtonAction() {
        try {
            Main.switchToLogin();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
