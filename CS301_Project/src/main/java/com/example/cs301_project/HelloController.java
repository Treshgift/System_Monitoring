package com.example.cs301_project;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class HelloController {
    public VBox buttonClicked;
    @FXML
    private Label welcomeText;
    @FXML
    private Label ClickMe_Label;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
    @FXML
    protected void ButtonClicked() {ClickMe_Label.setText("Hello World!");}
}