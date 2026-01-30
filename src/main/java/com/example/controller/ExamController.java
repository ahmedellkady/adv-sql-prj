package com.example.controller;

import com.example.model.Choice;
import com.example.model.Question;
import com.example.service.ExamService;
import com.example.ui.SceneNavigator;
import com.example.ui.Session;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.util.List;

public class ExamController {

    @FXML
    private Label headerLabel;

    @FXML
    private VBox questionsBox;

    @FXML
    private Button submitBtn;

    private SceneNavigator nav;
    private Session session;

    private final ExamService examService = new ExamService();

    public void init(SceneNavigator nav, Session session) {
        this.nav = nav;
        this.session = session;
        loadExam();
    }

    private void loadExam() {
        questionsBox.getChildren().clear();

        int examId = session.getSelectedExam().getExamId();

        headerLabel.setText(
                "Exam | Course: " +
                        session.getSelectedCourse().getName());

        List<Question> questions = examService.getExamQuestions(examId);

        List<Integer> questionIds = questions.stream().map(Question::getQuestionId).toList();

        session.initExamAnswers(questionIds);

        int index = 1;
        for (Question q : questions) {
            questionsBox.getChildren().add(
                    buildQuestionBox(index++, q));
        }
    }

    private VBox buildQuestionBox(int index, Question question) {

        VBox box = new VBox(8);
        box.setStyle("""
                    -fx-padding: 10;
                    -fx-border-color: #cccccc;
                    -fx-border-radius: 5;
                """);

        Label qLabel = new Label(
                index + ") " + question.getQuestionText()
                        + " (" + question.getType() + " - " + question.getGrade() + " pts)");
        qLabel.setWrapText(true);
        qLabel.setStyle("-fx-font-weight: bold;");

        ToggleGroup group = new ToggleGroup();

        List<Choice> choices = examService.getChoicesForQuestion(
                question.getQuestionId());

        for (Choice c : choices) {
            RadioButton rb = new RadioButton(c.getChoiceText());
            rb.setToggleGroup(group);
            rb.setWrapText(true);

            rb.setOnAction(e -> session.setCurrentChoices(
                    question.getQuestionId(), c.getChoiceId()));

            box.getChildren().add(rb);
        }

        box.getChildren().add(0, qLabel);
        return box;
    }

    
}
