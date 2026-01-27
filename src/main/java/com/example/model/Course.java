package com.example.model;

public class Course {
    private final int courseId;
    private final String name;
    private final int duration;

    public Course(int courseId, String name, int duration) {
        this.courseId = courseId;
        this.name = name;
        this.duration = duration;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getName() {
        return name;
    }

    public int getDuration() {
        return duration;
    }

    @Override
    public String toString() {
        return "Course [courseId=" + courseId + ", name=" + name + ", duration=" + duration + "]";
    }

    
}
