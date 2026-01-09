package com.example.studentmangementsystem;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class TeacherDashboardController {

    @FXML
    private Button attendanceButton;

    @FXML
    private Button mathQuestionButton; // New button

    @FXML
    private Stage stage;
    private Scene scene;
    private Parent root;

    @FXML
    private void initialize() {
        attendanceButton.setOnAction(this::switchToAttendance);
        mathQuestionButton.setOnAction(this::switchToMathQuestions); // Set action for new button
    }

    @FXML
    public void switchToScene2(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("TeacherForm.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void switchToLogOut(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("Logout.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void switchToAttendance(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("AttendanceForm.fxml"));
            stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // New method to switch to the math questions form
    @FXML
    private void switchToMathQuestions(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("MathQuestion.fxml"));
            stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
