package com.example.userinterfaceassignment;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;


public class UserInterfaceApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(UserInterfaceApplication.class.getResource("UserInterfaceAssignment.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        scene.getStylesheets().add(UserInterfaceApplication.class.getResource("UserInterfaceAssignment.css").toExternalForm());
        stage.setTitle("User Interface Assignment");
        stage.setScene(scene);
        stage.show();
    }
}
