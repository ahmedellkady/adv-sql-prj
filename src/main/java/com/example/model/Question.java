package com.example.model;

public class Question {
    private final int questionId;
    private final String type;
    private final String questionText;
    private final int grade;
    private final int courseId;

    public Question(int questionId, String type, String questionText, int grade, int courseId) {
        this.questionId = questionId;
        this.type = type;
        this.grade = grade;
        this.courseId = courseId;
        this.questionText = questionText;
    }

    public int getQuestionId() {
        return questionId;
    }

    public String getType() {
        return type;
    }

    public int getGrade() {
        return grade;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getQuestionText() {
        return questionText;
    }

    
}
