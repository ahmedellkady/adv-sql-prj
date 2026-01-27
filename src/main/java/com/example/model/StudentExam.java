package com.example.model;

import java.time.LocalDateTime;

public class StudentExam {
    private int studentExamId;
    private int studentId;
    private int examId;
    private Integer score;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String status;

    public StudentExam(int studentExamId, int studentId, int examId, Integer score, LocalDateTime startTime,
            LocalDateTime endTime, String status) {
        this.studentExamId = studentExamId;
        this.studentId = studentId;
        this.examId = examId;
        this.score = score;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
    }

    public int getStudentExamId() {
        return studentExamId;
    }

    public void setStudentExamId(int studentExamId) {
        this.studentExamId = studentExamId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getExamId() {
        return examId;
    }

    public void setExamId(int examId) {
        this.examId = examId;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    
}
