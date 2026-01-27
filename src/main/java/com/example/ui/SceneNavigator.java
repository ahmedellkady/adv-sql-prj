package com.example.ui;

import com.example.controller.*;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneNavigator {
    private final Stage stage;
    private final Session session;

    public SceneNavigator(Stage stage, Session session) {
        this.stage = stage;
        this.session = session;
    }

    public void goToLogin() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
            Parent root = loader.load();
            LoginController controller = loader.getController();
            controller.init(this, session);
            stage.setScene(new Scene(root, 520, 300));
        } catch (Exception e) {
            throw new RuntimeException("Failed to load login scene", e);
        }
    }

    public void goToStudentCourses() {
        try {
            System.out.println(session.getCurrentStudent().getName() + ", id: " + session.getCurrentStudent().getStudentId());
        } catch (Exception e) {
            throw new RuntimeException("Failed to load Courses scene", e);
        }
    }
}
