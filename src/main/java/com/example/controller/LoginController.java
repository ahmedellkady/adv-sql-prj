package com.example.controller;

import com.example.model.Student;
import com.example.service.AuthService;
import com.example.ui.*;
import com.example.util.Validation;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    
    @FXML
    private TextField emailField;
    
    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    @FXML
    private Button loginButton;

    private SceneNavigator nav;
    private Session session;

    private final AuthService authService = new AuthService();

    public void init(SceneNavigator nav, Session session) {
        this.nav = nav;
        this.session = session;
        messageLabel.setText("");
    }

    @FXML
    private void onLogin() {
        messageLabel.setText("");

        String studentEmail = emailField.getText();
        String studentPassword = passwordField.getText();

        if (!Validation.isNotBlank(studentEmail) || !Validation.isNotBlank(studentPassword)) {
            messageLabel.setText("Please enter email and password.");
            return;
        }

        String email = Validation.tryParseString(studentEmail);
        if (email == null) {
            messageLabel.setText("Invalid email.");
            return;
        }

        Student student = authService.login(studentEmail, studentPassword);
        if (student == null) {
            messageLabel.setText("Invalid Credentials.");
            return;
        }

        session.setCurrentStudent(student);
        // session.clearExamContext();
        nav.goToStudentCourses();
    }
}
