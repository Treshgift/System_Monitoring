package com.example.cs301_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;

import java.io.IOException;

public class FirstController {

    @FXML
    private ComboBox<String> ComboBox;
    @FXML
    private Button Button_Clicked;

    @FXML
    public void initialize() {
        // Dummy port options
        ComboBox.getItems().addAll("COM1", "COM2", "COM3");


        // Show button only after a port is selected
        ComboBox.setOnAction(event -> {
            if (ComboBox.getValue() != null) {
                Button_Clicked.setVisible(true);
            }
        });
    }

    @FXML
    private void handleStartButton(ActionEvent event) {
        System.out.println(" Start button clicked!");

        try {
            // Correct path since Monitor.fxml is directly inside resources
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Monitor.fxml"));
            Parent monitorRoot = loader.load();

            // Get current stage from the event
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(monitorRoot));
            stage.setTitle("System Monitor");
            stage.show();

        } catch (IOException e) {
            System.err.println(" Failed to load Monitor.fxml: " );

        }
    }
}
