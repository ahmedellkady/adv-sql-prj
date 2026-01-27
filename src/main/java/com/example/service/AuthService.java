package com.example.service;

import com.example.dao.StudentDao;
import com.example.model.Student;

public class AuthService {
    private final StudentDao studentDao = new StudentDao();

    public Student login(String email, String password) {
        return studentDao.loginByEmail(email, password);
    }
}
