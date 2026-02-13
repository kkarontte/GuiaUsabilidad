package com.example.mavenproject2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class SecondaryController {

    @FXML
    private Label secondaryLabel;

    @FXML
    public void initialize() {
        secondaryLabel.setText("Ventana secundaria - ejemplos o ejercicios de usabilidad");
    }
}
