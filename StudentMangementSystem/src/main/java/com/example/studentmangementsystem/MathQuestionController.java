package com.example.studentmangementsystem;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class MathQuestionController {

    @FXML
    private TextField question1;

    @FXML
    private TextField question2;

    @FXML
    private TextField question3;

    private Stage stage;
    private Scene scene;

    @FXML
    private void handleSubmit() {
        // Retrieve the answers
        String answer1 = question1.getText();
        String answer2 = question2.getText();
        String answer3 = question3.getText();

        // Write the answers to a CSV file
        try (PrintWriter writer = new PrintWriter(new FileWriter("answers.csv", true))) {
            writer.printf("%s,%s,%s%n", answer1, answer2, answer3);
            System.out.println("Answers saved to CSV file.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleBack(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("TeacherDashboard.fxml"));
            stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
