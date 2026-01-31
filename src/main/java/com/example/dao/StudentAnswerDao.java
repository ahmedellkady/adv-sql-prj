package com.example.dao;

import java.sql.CallableStatement;
import java.sql.Connection;

public class StudentAnswerDao {

    public void saveStudentAnswer(int studentExamId, int questionId, Integer choiceId, String answerText, int awardedGrade) {
        String call = "{call sp_student_answer_create(?, ?, ?, ?, ?)}";

        try (Connection con = Db.getConnection();
                CallableStatement cs = con.prepareCall(call)) {
            cs.setInt(1, studentExamId);
            cs.setInt(2, questionId);

            if (choiceId != null) {
                cs.setInt(3, choiceId);
            } else {
                cs.setNull(3, java.sql.Types.INTEGER);
            }

            cs.setString(4, answerText);
            cs.setInt(5, awardedGrade);
            cs.execute();
        } catch (Exception e) {
            throw new RuntimeException("Save student answer failed: " + e.getMessage(), e);
        }
    }
}
