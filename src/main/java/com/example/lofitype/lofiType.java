package com.example.lofitype;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class lofiType extends Application {
    lofiTypeController obj;
    @Override
    public void start(Stage primaryStage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("lofiType.fxml"));
        Parent root = loader.load();

        // Now get controller after FXML is loaded
        obj = loader.getController();
        obj.settingUp();  // this method will fill the HBox

        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.setTitle("lofiType");
        primaryStage.show();
    }



    public static void main(String[] args) {
        launch();
    }

}
