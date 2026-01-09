module com.example.studentmangementsystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.logging;


    opens com.example.studentmangementsystem to javafx.fxml;
    exports com.example.studentmangementsystem;
}