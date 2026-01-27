package com.example.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.example.model.Course;

public class CoursesDao {
    
    public List<Course> getCoursesForStudent(int studentId) {
        String call = "{CALL sp_student_courses_get_all(?)}";
        List<Course> out = new ArrayList<>();

        try (Connection con = Db.getConnection();
            CallableStatement cs = con.prepareCall(call)) {

            cs.setInt(1, studentId);

            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {
                    out.add(new Course(rs.getInt("course_id"), rs.getString("name"), rs.getInt("duration")));
                }
            }

            return out;
        } catch (Exception e) {
            throw new RuntimeException("Get courses for student failed: " + e.getMessage(), e);
        }
    }
}
