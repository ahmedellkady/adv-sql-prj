package com.example;

import com.example.ui.*;

import javafx.application.Application;
import javafx.stage.Stage;


public class App extends Application {

    @Override
    public void start(Stage stage) {
        Session session = new Session();
        SceneNavigator nav = new SceneNavigator(stage, session);

        stage.setTitle("Examination System");
        nav.goToLogin();
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
