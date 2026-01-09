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

import java.io.IOException;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class LibraryFormController {

    @FXML
    private TextField studentNameField;

    @FXML
    private TextField studentIdField;

    @FXML
    private TextField bookCodeField;

    @FXML
    private TextField contactField;

    @FXML
    private TextField bookNameField;

    @FXML
    private DatePicker issueDatePicker;

    @FXML
    private Button saveButton;

    @FXML
    private Button backButton;

    private static final String CSV_FILE_PATH = "library_data.csv";

    @FXML
    private void initialize() {
        saveButton.setOnAction(event -> saveData());
        backButton.setOnAction(event -> handleBackButtonAction());
    }

    private void saveData() {
        String studentName = studentNameField.getText();
        String studentId = studentIdField.getText();
        String bookCode = bookCodeField.getText();
        String contact = contactField.getText();
        String bookName = bookNameField.getText();
        LocalDate issueDate = issueDatePicker.getValue();

        if (studentName.isEmpty() || studentId.isEmpty() || bookCode.isEmpty() || contact.isEmpty() || bookName.isEmpty() || issueDate == null) {
            showAlert("Error", "Please fill in all fields.");
            return;
        }

        List<String> data = Arrays.asList(studentName, studentId, bookCode, contact, bookName, issueDate.toString());

        CSVUtils.writeLine(CSV_FILE_PATH, data);

        System.out.println("Library Data Saved:");
        System.out.println("Student Name: " + studentName);
        System.out.println("Student ID: " + studentId);
        System.out.println("Book Code: " + bookCode);
        System.out.println("Contact: " + contact);
        System.out.println("Book Name: " + bookName);
        System.out.println("Issue Date: " + issueDate);

        showAlert("Success", "Data saved successfully.");
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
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
