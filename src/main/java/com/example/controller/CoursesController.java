package com.example.controller;

import java.util.List;

import com.example.model.Course;
import com.example.model.Exam;
import com.example.service.CoursesService;
import com.example.service.ExamService;
import com.example.ui.SceneNavigator;
import com.example.ui.Session;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

public class CoursesController {
    
    @FXML
    private Label welcomeLabel;

    @FXML
    private ListView<Course> coursesList;

    private SceneNavigator nav;
    private Session session;

    private CoursesService courseService = new CoursesService();

    @FXML
    public void init(SceneNavigator nav, Session session) {
        this.nav = nav;
        this.session = session;

        welcomeLabel.setText("Welcome " + session.getCurrentStudent().getName() + "!");

        loadCourses();
    }
    
    private void loadCourses() {
        List<Course> courses = courseService.getCoursesForStudent(session.getCurrentStudent().getStudentId());
        coursesList.setItems(FXCollections.observableArrayList(courses));
    }

    @FXML
    private void onOpenExam() {
        Course selected = coursesList.getSelectionModel().getSelectedItem();

        if (selected == null) {
            new Alert(Alert.AlertType.WARNING, "Select a course first").showAndWait();
            return;
        }

        ExamService examService = new ExamService();
        Exam exam = examService.generateExam(selected.getCourseId(), session.getCurrentStudent().getStudentId());

        session.setSelectedCourse(selected);
        session.setSelectedExam(exam);

        nav.goToExam();
    }
}
