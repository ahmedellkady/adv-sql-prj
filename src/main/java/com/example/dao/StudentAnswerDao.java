package com.example.dao;

import java.sql.CallableStatement;
import java.sql.Connection;

public class StudentAnswerDao {

    public void saveStudentAnswer(int examId, int studentId, int questionId, Integer choiceId, String answerText) {
        String call = "{call sp_student_answer_create(?, ?, ?, ?, ?)}";

        try (Connection con = Db.getConnection();
                CallableStatement cs = con.prepareCall(call)) {
            cs.setInt(1, examId);
            cs.setInt(2, studentId);
            cs.setInt(3, questionId);

            if (choiceId != null) {
                cs.setInt(4, choiceId);
            } else {
                cs.setNull(4, java.sql.Types.INTEGER);
            }

            cs.setString(5, answerText);
            cs.execute();
        } catch (Exception e) {
            throw new RuntimeException("Save student answer failed: " + e.getMessage(), e);
        }
    }
}
