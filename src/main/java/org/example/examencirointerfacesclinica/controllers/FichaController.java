package org.example.examencirointerfacesclinica.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class FichaController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
