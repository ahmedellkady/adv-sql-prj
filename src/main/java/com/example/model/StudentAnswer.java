package com.example.model;

public class StudentAnswer {
    private int studentExamId;
    private int questionId;
    private int choiceId;

    public StudentAnswer(int studentExamId, int questionId, int choiceId) {
        this.studentExamId = studentExamId;
        this.questionId = questionId;
        this.choiceId = choiceId;
    }

    public int getStudentExamId() {
        return studentExamId;
    }

    public void setStudentExamId(int studentExamId) {
        this.studentExamId = studentExamId;
    }

    public int getQuestionId() {
        return questionId;
    }

    public void setQuestionId(int questionId) {
        this.questionId = questionId;
    }

    public int getChoiceId() {
        return choiceId;
    }

    public void setChoiceId(int choiceId) {
        this.choiceId = choiceId;
    }

    
}
