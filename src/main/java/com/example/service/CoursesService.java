package com.example.service;

import java.util.List;

import com.example.dao.CoursesDao;
import com.example.model.Course;

public class CoursesService {
    
    private final CoursesDao courseDao = new CoursesDao();

    public List<Course> getCoursesForStudent(int studentId) {
        return courseDao.getCoursesForStudent(studentId);
    }
}
