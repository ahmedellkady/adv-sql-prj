package com.example.model;

public class Student {
    private final int studentId;
    private final String name;
    private final String email;
    private final String password;
    private final String phone;
    private final int deptId;
    
    public Student(int studentId, String name, String email, String password, String phone, int deptId) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.deptId = deptId;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getPhone() {
        return phone;
    }

    public int getDeptId() {
        return deptId;
    }

    
}
