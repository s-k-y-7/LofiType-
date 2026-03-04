package com.example.lofitype;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class lofiTypeResult {
    @FXML
    Label speed;
    @FXML
    Label accuracy;

    public void setWpm(String wpm, String acc) {
        speed.setText(String.valueOf(wpm + " WPM"));
        accuracy.setText(String.valueOf("Accuracy: " + acc + " %"));
    }
}
