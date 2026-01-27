package com.example.ui;

import java.time.LocalDateTime;

import com.example.model.*;

public class Session {
    private Student currentStudent;
    private Exam selectedExam;
    private Integer lastScore;
    private Integer lastTotal;
    private Course selectedCourse;
    private Integer currentStudentExamId;
    private LocalDateTime currentStartTime;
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
    
}
