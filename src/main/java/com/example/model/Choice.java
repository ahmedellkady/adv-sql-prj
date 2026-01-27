package com.example.model;

public class Choice {
    private final int choiceId;
    private final String choiceText;
    private final boolean isCorrect;
    private final int questionId;

    public Choice(int choiceId, String choiceText, boolean isCorrect, int questionId) {
        this.choiceId = choiceId;
        this.choiceText = choiceText;
        this.isCorrect = isCorrect;
        this.questionId = questionId;
    }

    public int getChoiceId() {
        return choiceId;
    }

    public String getChoiceText() {
        return choiceText;
    }

    public boolean isCorrect() {
        return isCorrect;
    }

    public int getQuestionId() {
        return questionId;
    }

    
}
