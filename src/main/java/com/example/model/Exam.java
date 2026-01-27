package com.example.model;

import java.time.LocalDate;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;

public class Exam {
    private final IntegerProperty examId = new SimpleIntegerProperty();
    private final ObjectProperty<LocalDate> examDate = new SimpleObjectProperty<>();
    private final IntegerProperty totalGrade = new SimpleIntegerProperty();

    public Exam(int examId, LocalDate examDate, int totalGrade) {
        this.examId.set(examId);
        this.examDate.set(examDate);
        this.totalGrade.set(totalGrade);
    }

    public int getExamId() {
        return examId.get();
    }

    public LocalDate getExamDate() {
        return examDate.get();
    }

    public int getTotalGrade() {
        return totalGrade.get();
    }

    public IntegerProperty examIdProperty() {
        return examId;
    }

    public ObjectProperty<LocalDate> examDateProperty() {
        return examDate;
    }

    public IntegerProperty totalGradeProperty() {
        return totalGrade;
    }
    
}
