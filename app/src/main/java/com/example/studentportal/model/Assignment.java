package com.example.studentportal.model;

public class Assignment {
    private String title;
    private String courseCode;
    private String dueDate;
    private String status;

    public Assignment(String title, String courseCode, String dueDate, String status) {
        this.title = title;
        this.courseCode = courseCode;
        this.dueDate = dueDate;
        this.status = status;
    }

    public String getTitle() {
        return title;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getDueDate() {
        return dueDate;
    }

    public String getStatus() {
        return status;
    }
}
