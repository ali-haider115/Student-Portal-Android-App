package com.example.studentportal.model;

public class Course {
    private String courseId;
    private String courseName;
    private String instructorName;
    private int creditHours;
    private String grade;
    private String schedule;

    public Course(String courseId, String courseName, String instructorName, int creditHours, String grade, String schedule) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.instructorName = instructorName;
        this.creditHours = creditHours;
        this.grade = grade;
        this.schedule = schedule;
    }

    public Course(String courseId, String courseName, String instructorName, int creditHours) {
        this(courseId, courseName, instructorName, creditHours, "A", "TBD");
    }

    public String getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public int getCreditHours() {
        return creditHours;
    }

    public String getGrade() {
        return grade;
    }

    public String getSchedule() {
        return schedule;
    }

    public String getCode() {
        return courseId;
    }

    public String getTitle() {
        return courseName;
    }

    public String getInstructor() {
        return instructorName;
    }

    public int getCredits() {
        return creditHours;
    }
}
