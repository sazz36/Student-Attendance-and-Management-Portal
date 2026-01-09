package com.example.studentmangementsystem;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class AttendanceFormController {

    @FXML
    private Label titleLabel;

    @FXML
    private Label nameLabel;

    @FXML
    private Label studentIdLabel;

    @FXML
    private Label facultyLabel;

    @FXML
    private Label dateLabel;

    @FXML
    private Label statusLabel;

    @FXML
    private DatePicker datePicker;

    @FXML
    private TextField nameField;

    @FXML
    private TextField studentIdField;

    @FXML
    private ComboBox<String> facultyComboBox;

    @FXML
    private RadioButton absentRadioButton;

    @FXML
    private Button saveButton;

    @FXML
    private Button cancelButton;

    private ToggleGroup statusGroup;

    @FXML
    private void initialize() {
        statusGroup = new ToggleGroup();
        absentRadioButton.setToggleGroup(statusGroup);

        facultyComboBox.getItems().addAll("Science", "Arts", "Commerce");

        saveButton.setOnAction(event -> saveAttendance());
        cancelButton.setOnAction(event -> handleCancelButtonAction());
    }

    private void saveAttendance() {
        String name = nameField.getText();
        String studentId = studentIdField.getText();
        String faculty = facultyComboBox.getValue();
        String date = datePicker.getValue().toString();
        RadioButton selectedStatus = (RadioButton) statusGroup.getSelectedToggle();
        String status = selectedStatus != null ? selectedStatus.getText() : "Not Specified";

        try (PrintWriter writer = new PrintWriter(new FileWriter("attendance.csv", true))) {
            writer.println(name + "," + studentId + "," + faculty + "," + date + "," + status);
            System.out.println("Attendance saved to CSV file.");
        } catch (IOException e) {
            e.printStackTrace();
        }

        clearForm();
    }

    private void handleCancelButtonAction() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("TeacherDashboard.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) cancelButton.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void clearForm() {
        nameField.clear();
        studentIdField.clear();
        facultyComboBox.setValue(null);
        datePicker.setValue(null);
        statusGroup.selectToggle(null);
    }
}
