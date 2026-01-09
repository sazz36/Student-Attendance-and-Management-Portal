package com.example.studentmangementsystem;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    private static Stage primaryStage;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        Main.primaryStage = primaryStage;
        // Load the initial scene (login page)
        Parent root = FXMLLoader.load(getClass().getResource("LoginForm.fxml"));
        primaryStage.setTitle("Login");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    public static void switchToLogin() throws Exception {
        Parent root = FXMLLoader.load(Main.class.getResource("LoginForm.fxml"));
        primaryStage.setScene(new Scene(root));
        primaryStage.setTitle("Login");
        primaryStage.show();
    }

    public static void switchToStudentDashboard() throws Exception {
        Parent root = FXMLLoader.load(Main.class.getResource("StudentDashboard.fxml"));
        primaryStage.setScene(new Scene(root));
        primaryStage.setTitle("Student Dashboard");
        primaryStage.show();
    }

    public static void switchToAdminDashboard() throws Exception {
        Parent root = FXMLLoader.load(Main.class.getResource("AdminDashboard.fxml"));
        primaryStage.setScene(new Scene(root));
        primaryStage.setTitle("Admin Dashboard");
        primaryStage.show();
    }

    public static void switchToTeacherDashboard() throws Exception {
        Parent root = FXMLLoader.load(Main.class.getResource("TeacherDashboard.fxml"));
        primaryStage.setScene(new Scene(root));
        primaryStage.setTitle("Teacher Dashboard");
        primaryStage.show();
    }

    public static void switchToCreateAccount() throws Exception {
        Parent root = FXMLLoader.load(Main.class.getResource("RegisterForm.fxml"));
        primaryStage.setScene(new Scene(root));
        primaryStage.setTitle("Create Account");
        primaryStage.show();
    }
}
