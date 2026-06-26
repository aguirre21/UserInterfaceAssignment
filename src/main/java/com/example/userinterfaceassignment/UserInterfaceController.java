package com.example.userinterfaceassignment;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class UserInterfaceController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("not working");
    }
}
