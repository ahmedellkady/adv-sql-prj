package com.example.service;

import com.example.dao.ExamDao;
import com.example.dao.StudentAnswerDao;
import com.example.model.Choice;
import com.example.model.Exam;
import com.example.model.Question;

import java.util.List;
import java.util.Map;

public class ExamService {

    private final ExamDao examDao = new ExamDao();
    private final StudentAnswerDao studentAnswerDao = new StudentAnswerDao();

    public Exam generateExam(int courseId, int studentId) {
        return examDao.generateExam(courseId, studentId);
    }

    public List<Question> getExamQuestions(int examId) {
        return examDao.getQuestionsByExamId(examId);
    }

    public List<Choice> getChoicesForQuestion(int questionId) {
        return examDao.getChoicesByQuestionId(questionId);
    }

    public void submitExamAnswers(int examId, int studentId, Map<Integer, Integer> answers) {
        for (Map.Entry<Integer, Integer> entry : answers.entrySet()) {
            int questionId = entry.getKey();
            Integer choiceId = entry.getValue();

            if (choiceId == null) {
                continue;
            }

            studentAnswerDao.saveStudentAnswer(examId, studentId, questionId, choiceId, null);
        }
    }

    public int correctExam(int studentId, int examId) {
        return examDao.correctExam(studentId, examId);
    }
}
