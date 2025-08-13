module com.example.cs301_project {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;
    requires jdk.management;

    opens com.example.cs301_project to javafx.fxml;
    exports com.example.cs301_project;
}