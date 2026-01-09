package com.example.studentmangementsystem;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class AttandanceController {

    @FXML
    private TableView<StudentAttendance> attendanceTable;

    @FXML
    private TableColumn<StudentAttendance, String> nameColumn;

    @FXML
    private TableColumn<StudentAttendance, String> studentIdColumn;

    @FXML
    private TableColumn<StudentAttendance, String> facultyColumn;

    @FXML
    private TableColumn<StudentAttendance, String> dateColumn;

    @FXML
    private TableColumn<StudentAttendance, String> statusColumn;

    @FXML
    private Button backButton;

    @FXML
    private void initialize() {
        // Initialize columns with corresponding property names
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        studentIdColumn.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        facultyColumn.setCellValueFactory(new PropertyValueFactory<>("faculty"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        List<StudentAttendance> attendanceList = readAttendanceCSV("path/to/attendance.csv");
        attendanceTable.getItems().setAll(attendanceList);

        backButton.setOnAction(event -> handleBackButtonAction());
    }

    private List<StudentAttendance> readAttendanceCSV(String filePath) {
        List<StudentAttendance> attendanceList = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == 5) { // Ensure there are exactly 5 columns
                    StudentAttendance attendance = new StudentAttendance(
                            values[0],  // Name
                            values[1],  // Student ID
                            values[2],  // Faculty
                            values[3],  // Date
                            values[4]   // Status
                    );
                    attendanceList.add(attendance);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return attendanceList;
    }

    private void handleBackButtonAction() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("AdminDashboard.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) backButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Admin Dashboard");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

// Updated StudentAttendance class to include more fields
class StudentAttendance {
    private String name;
    private String studentId;
    private String faculty;
    private String date;
    private String status;

    public StudentAttendance(String name, String studentId, String faculty, String date, String status) {
        this.name = name;
        this.studentId = studentId;
        this.faculty = faculty;
        this.date = date;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getFaculty() {
        return faculty;
    }

    public String getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }
}
