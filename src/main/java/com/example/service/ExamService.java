package com.example.service;

import com.example.dao.ExamDao;
import com.example.model.Choice;
import com.example.model.Exam;
import com.example.model.Question;

import java.util.List;

public class ExamService {

    private final ExamDao examDao = new ExamDao();

    public Exam generateExam(int courseId, int studentId) {
        return examDao.generateExam(courseId, studentId);
    }

    public List<Question> getExamQuestions(int examId) {
        return examDao.getQuestionsByExamId(examId);
    }

    public List<Choice> getChoicesForQuestion(int questionId) {
        return examDao.getChoicesByQuestionId(questionId);
    }
}
