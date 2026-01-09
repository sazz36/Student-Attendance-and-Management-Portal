package com.example.studentmangementsystem;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AdminDashboardController {

    private static final Logger LOGGER = Logger.getLogger(AdminDashboardController.class.getName());

    @FXML
    private Button AdminFormButton;

    @FXML
    private Button logoutButton;

    @FXML
    private Button attendanceButton;

    @FXML
    private void initialize() {
        if (AdminFormButton != null) {
            AdminFormButton.setOnAction(event -> loadScene("AdminForm.fxml"));
        } else {
            LOGGER.log(Level.SEVERE, "AdminFormButton is null");
        }

        if (logoutButton != null) {
            logoutButton.setOnAction(event -> handleLogoutButtonAction());
        } else {
            LOGGER.log(Level.SEVERE, "logoutButton is null");
        }

        if (attendanceButton != null) {
            attendanceButton.setOnAction(event -> loadAttendanceScene());
        } else {
            LOGGER.log(Level.SEVERE, "attendanceButton is null");
        }
    }

    private void loadScene(String fxmlFileName) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFileName));
            Parent root = loader.load();
            Stage stage = (Stage) AdminFormButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Admin System");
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
            LOGGER.log(Level.SEVERE, "Failed to switch to login scene", e);
            e.printStackTrace();
        }
    }

    private void loadAttendanceScene() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("AttandanceList.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) attendanceButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Attendance List");
            stage.show();
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Failed to load Attendance scene", e);
        }
    }
}
