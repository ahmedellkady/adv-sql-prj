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
import java.util.Map;
import java.util.Optional;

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

    private Map<Integer, Integer> validateUnansweredQuestions() {

        Map<Integer, Integer> answers = session.getCurrentChoices();

        long unanswered = answers.values()
                .stream()
                .filter(v -> v == null)
                .count();

        if (unanswered == 0) {
            return answers;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Unanswered Questions");
        alert.setHeaderText("You have " + unanswered + " unanswered question(s).");
        alert.setContentText("Do you want to submit the exam anyway?");

        ButtonType submit = new ButtonType("Submit Anyway");
        ButtonType back = new ButtonType("Go Back", ButtonBar.ButtonData.CANCEL_CLOSE);

        alert.getButtonTypes().setAll(submit, back);

        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == submit) {
            return answers;
        }

        return null;
    }

    @FXML
    private void onSubmit() {

        Map<Integer, Integer> answers = validateUnansweredQuestions();

        if (answers == null) {
            return;
        }

        examService.submitExamAnswers(session.getSelectedExam().getExamId(),
                session.getCurrentStudent().getStudentId(),
                answers);

        int totalGrade = examService.correctExam(
                session.getCurrentStudent().getStudentId(),
                session.getSelectedExam().getExamId());

        session.setLastScore(totalGrade);
        session.setLastTotal(session.getSelectedExam().getTotalGrade());

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Results");
        alert.setHeaderText(
                "You scored " + totalGrade +
                        " out of " + session.getSelectedExam().getTotalGrade());
        alert.showAndWait();

        submitBtn.setDisable(true);
    }

}
