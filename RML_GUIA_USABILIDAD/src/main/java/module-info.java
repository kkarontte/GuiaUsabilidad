module com.example.mavenproject2 {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.mavenproject2 to javafx.fxml;
    exports com.example.mavenproject2;
}
