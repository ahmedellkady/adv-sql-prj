package com.example.ui;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.example.model.*;

public class Session {
    private Student currentStudent;
    private Exam selectedExam;
    private Integer lastScore;
    private Integer lastTotal;
    private Course selectedCourse;
    private Integer currentStudentExamId;
    private LocalDateTime currentStartTime;
    private Map<Integer, Integer> currentChoices = new HashMap<>();
    public Student getCurrentStudent() {
        return currentStudent;
    }
    public void setCurrentStudent(Student currentStudent) {
        this.currentStudent = currentStudent;
    }
    public Exam getSelectedExam() {
        return selectedExam;
    }
    public void setSelectedExam(Exam selectedExam) {
        this.selectedExam = selectedExam;
    }
    public Integer getLastScore() {
        return lastScore;
    }
    public void setLastScore(Integer lastScore) {
        this.lastScore = lastScore;
    }
    public Integer getLastTotal() {
        return lastTotal;
    }
    public void setLastTotal(Integer lastTotal) {
        this.lastTotal = lastTotal;
    }
    public Course getSelectedCourse() {
        return selectedCourse;
    }
    public void setSelectedCourse(Course selectedCourse) {
        this.selectedCourse = selectedCourse;
    }
    public Integer getCurrentStudentExamId() {
        return currentStudentExamId;
    }
    public void setCurrentStudentExamId(Integer currentStudentExamId) {
        this.currentStudentExamId = currentStudentExamId;
    }
    public LocalDateTime getCurrentStartTime() {
        return currentStartTime;
    }
    public void setCurrentStartTime(LocalDateTime currentStartTime) {
        this.currentStartTime = currentStartTime;
    }
    public Map<Integer, Integer> getCurrentChoices() {
        return currentChoices;
    }
    public void setCurrentChoices(int questionId, int choiceId) {
        this.currentChoices.put(questionId, choiceId);
    }

    public void clearCurrentChoices() {
        this.currentChoices.clear();
    }

    public void initExamAnswers(List<Integer> questionIds) {
        currentChoices.clear();
        for (Integer qId : questionIds) {
            currentChoices.put(qId, null);
        }
    }
}
