package com.example.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.example.model.Student;

public class StudentDao {
    
    public Student loginByEmail(String email, String password) {
        
        String sql = "{CALL sp_student_get_by_email_and_pass(?, ?)}";

        try (Connection con = Db.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }

                return new Student(
                        rs.getInt("student_id"), 
                        rs.getString("name"), 
                        rs.getString("email"), 
                        rs.getString("password_hash"),
                        rs.getString("phone"), 
                        rs.getInt("dept_id")
                );
            }
        } catch (Exception e) {
            throw new RuntimeException("Login procedure failed: " + e.getMessage(), e);
        }
    }
}
