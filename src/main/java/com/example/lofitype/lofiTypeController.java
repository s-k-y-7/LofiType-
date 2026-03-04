package com.example.lofitype;

import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.util.Random;
import java.util.ResourceBundle;

public class lofiTypeController implements Initializable {
    @FXML
    private TextFlow testTextContainer;

    @FXML
    private Label timerLabel;

    @FXML
    private TextField myTextField;
    int i = 0;
    boolean timerStarted = false;
    int timeSeconds = 60;
    private Timeline timeline;
    int wpm = 0;
    double acc = 0;


    public void settingUp(){
        //testTextContainer.setSpacing(0);
        for (char c: testText.toCharArray()){
            Text letter = new Text(String.valueOf(c));
            letter.setStyle("-fx-font-size: 20px;");
            testTextContainer.getChildren().add(letter);
        }
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        myTextField.setOnKeyPressed(event -> {
            if (!timerStarted) {
                startTimer(); // method to start the timer
                timerStarted = true;
            }

            String currentText = myTextField.getText();
            int caretPos = myTextField.getCaretPosition();

            if (event.getCode() == KeyCode.BACK_SPACE) {
                // Prevent deleting past the start of the current word
                if (caretPos > 0) {
                    char charBefore = currentText.charAt(caretPos - 1);
                    if (charBefore == ' ') {
                        event.consume(); // stop backspace
                        return;
                    }
                } else {
                    event.consume(); // prevent backspace at start
                    return;
                }
            }

            // Let backspace happen, then update colors after key press
            Platform.runLater(() -> {
                String updatedText = myTextField.getText();
                for (int j = 0; j < testTextContainer.getChildren().size(); j++) {
                    Text textNode = (Text) testTextContainer.getChildren().get(j);
                    if (j < updatedText.length()) {
                        String userChar = String.valueOf(updatedText.charAt(j));
                        String correctChar = textNode.getText();
                        if (userChar.equals(correctChar)) {
                            textNode.setStyle("-fx-fill: green; -fx-font-size: 20px;");
                        } else {
                            textNode.setStyle("-fx-fill: red; -fx-font-size: 20px;");
                        }
                    } else {
                        textNode.setStyle("-fx-fill: black; -fx-font-size: 20px;");
                    }
                }
            });


        });
        String[] targetWords = testText.trim().split(" +");

        myTextField.textProperty().addListener((obs, oldVal, newVal) -> {
            String[] typedWords = newVal.trim().split(" +");

            if (typedWords.length == targetWords.length && newVal.endsWith(" ")) {
                finishTest();  // Only finishes after the user types a space after the last word
            }
        });
        myTextField.textProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal.contains("  ")) {
                myTextField.setText(oldVal);  // Prevent double spaces
            }
        });

    }

    public void startTimer() {
        timeline = new Timeline(
            new KeyFrame(Duration.seconds(1), e -> {
                timeSeconds--;
                timerLabel.setText(String.valueOf(timeSeconds));
                if (timeSeconds <= 0) {
                    timeline.stop();
                    myTextField.setDisable(true);
                    finishTest();
                }
            })
        );
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }
    public void finishTest() {
        timeline.stop();  // Stop the timer

        // Count green and red characters
        int greenCount = 0, redCount = 0;
        for (Node node : testTextContainer.getChildren()) {
            if (node instanceof Text textNode) {
                String style = textNode.getStyle();
                if (style.contains("green")) greenCount++;
                else if (style.contains("red")) redCount++;
            }
        }

        int totalTyped = greenCount;
        int total = greenCount + redCount;
        int wpm = (int) (((double) totalTyped / 5) / ((60 - timeSeconds) / 60.0));
        double accuracy = ((double) ((double)totalTyped/(double) total)*100);
        // Save result to use later
        this.wpm = wpm;
        this.acc = Math.round(accuracy * 100.0) / 100.0;


        // First switch to loading/processing screen
        switchToProcessingScene();
    }

    public void switchToProcessingScene() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("processingScene.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) myTextField.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();

            // Wait for 2 seconds then switch to result scene
            PauseTransition delay = new PauseTransition(Duration.seconds(2));

            delay.setOnFinished(event -> switchToResultScene(stage, wpm));

            delay.play();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void switchToResultScene(Stage stage, int wpm) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("lofiTypeResult.fxml"));
            System.out.println(getClass().getResource("lofiTypeResult.fxml"));
            System.out.println("Trying to load FXML...");
            Parent root = loader.load();
            System.out.println("Loaded FXML!");


            // Get the result controller
            lofiTypeResult resultController = loader.getController();
            resultController.setWpm(Integer.toString(wpm), Double.toString(acc)); // Pass WPM

            //Stage stage = (Stage) myTextField.getScene().getWindow();

            stage.setScene(new Scene(root));
            System.out.println("Scene switched. Showing stage...");

            stage.show();
            stage.requestFocus();
            System.out.println("Result scene set!");
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("FXML load failed!");
        }
    }



    String[] allStrings = {
            "even some said eleven house office fish golden plaza rubber game northern olive ginger hotline mercy terror throne gymnast nut qualify",
            "faith severe pocket line grace north bubble jingle red heaven sing throat eclipse aqua jack music theme go death vain now lord custom",
            "javelin heart vital because open structure cancer rant given guarded water ocean turn juice kilos round bake it could same allow yawn",
            "cylinder animation though arson just kind will xerox something seven rifle wheel hand sin goblet aroma thrust rough approximately hat",
            "singer summer green open bright fort road new same love teeth relax junk fatal great never veins zebra dog hurt ashes lavender giraffe",
            "umbrella cup bottle pencil mat charger browser lamp plug roller floor shirt pillow chair salt ginger strainer container knife laundry",
            "methane dilute egg rust toy back home forever does long or not river land headline date boxing jump into lord heal free wait annoying",
            "marinate honey gender calendar throughput awesome new not now recycle ceiling blue fake room ride smart lurk garden two thousand sun",
            "camera haze evening sweet pink space apartment dust dark connected dented cello glass book protection faraway grassland skies tower it",
            "juggle grains throne animal height space cars up side down cloudy nap lunch certified fever white eyes account apollo settings charged"
    };
    Random randomNum = new Random();
    int testTextIndex = randomNum.nextInt(allStrings.length);
    String testText = allStrings[testTextIndex];

}
