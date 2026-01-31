package com.example.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.example.model.Choice;
import com.example.model.Exam;
import com.example.model.Question;

public class ExamDao {
    
    public Exam generateExam(int courseId, int studentId) {
        String call = "{call sp_generate_exam_for_student(?, ?)}";

        try (Connection con = Db.getConnection();
                CallableStatement cs = con.prepareCall(call)) {

            cs.setInt(1, courseId);
            cs.setInt(2, studentId);

            try (ResultSet rs = cs.executeQuery()) {
                if (rs.next()) {
                    return new Exam(rs.getInt("exam_id"), rs.getDate("exam_date").toLocalDate(),
                            rs.getInt("total_grade"));
                } else {
                    throw new RuntimeException("Failed to generate exam for course");
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Get exam for course failed: " + e.getMessage(), e);
        }
    }
    
    public List<Question> getQuestionsByExamId(int examId) {

        String sql = "{call sp_questions_by_exam_id(?)}";
        List<Question> questions = new ArrayList<>();

        try (Connection con = Db.getConnection();
            CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, examId);

            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {

                    Question q = new Question(
                        rs.getInt("question_id"),
                        rs.getString("type"),
                        rs.getString("question_text"),
                        rs.getInt("grade"),
                        rs.getInt("course_id")
                    );

                    questions.add(q);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to load exam questions", e);
        }

        return questions;
    }

    public List<Choice> getChoicesByQuestionId(int questionId) {

        String sql = "{call sp_choices_by_question_id(?)}";
        List<Choice> choices = new ArrayList<>();

        try (Connection con = Db.getConnection();
            CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, questionId);

            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {

                    Choice c = new Choice(
                        rs.getInt("choice_id"),
                        rs.getString("choice_text"),
                        rs.getInt("is_correct") == 1,
                        rs.getInt("question_id")
                    );

                    choices.add(c);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to load choices", e);
        }

        return choices;
    }

    public int correctExam(int studentId, int examId) {

        String call = "{call sp_correct_exam(?, ?)}";

        try (Connection con = Db.getConnection();
                CallableStatement cs = con.prepareCall(call)) {

            cs.setInt(1, studentId);
            cs.setInt(2, examId);

            ResultSet rs = cs.executeQuery();
            
            int totalGrade = 0;

            if (rs.next()) {
                totalGrade = rs.getInt("total_grade");
            }

            return totalGrade;
        } catch (Exception e) {
            throw new RuntimeException("Correct exam failed: " + e.getMessage(), e);
        }
    }

}
