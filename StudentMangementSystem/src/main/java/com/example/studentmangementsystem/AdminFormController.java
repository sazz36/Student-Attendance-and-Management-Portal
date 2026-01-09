package com.example.studentmangementsystem;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class AdminFormController {

    @FXML
    private TextField nameField;

    @FXML
    private TextField idField;

    @FXML
    private TextField usernameField;

    @FXML
    private TextField contactField;

    @FXML
    private Button saveButton;

    @FXML
    private Button backButton;

    private static final String CSV_FILE_PATH = "admin_data.csv";

    @FXML
    private void initialize() {
        saveButton.setOnAction(event -> handleSaveButtonAction());
        backButton.setOnAction(event -> handleBackButtonAction());
    }

    private void handleSaveButtonAction() {
        String name = nameField.getText();
        String id = idField.getText();
        String username = usernameField.getText();
        String contact = contactField.getText();

        List<String> data = Arrays.asList(name, id, username, contact);

        CSVUtils.writeLine(CSV_FILE_PATH, data);

        System.out.println("Admin Data Saved:");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Username: " + username);
        System.out.println("Contact: " + contact);
    }

    private void handleBackButtonAction() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("AdminDashboard.fxml")); // Adjust the path to your dashboard FXML
            Parent root = loader.load();
            Stage stage = (Stage) backButton.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
