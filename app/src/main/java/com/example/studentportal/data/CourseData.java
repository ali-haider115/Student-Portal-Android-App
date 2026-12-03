package com.example.studentportal.data;

import com.example.studentportal.model.Course;

import java.util.ArrayList;
import java.util.List;

public class CourseData {

    public static ArrayList<Course> getCourseList() {
        ArrayList<Course> courseList = new ArrayList<>();
        courseList.add(new Course("CS-301", "Data Structures & Algorithms", "Dr. Robert Vance", 4, "A", "Mon / Wed 09:00 AM"));
        courseList.add(new Course("CS-304", "Operating Systems", "Prof. Elena Rostova", 3, "A-", "Tue / Thu 11:00 AM"));
        courseList.add(new Course("CS-310", "Mobile Application Development", "Eng. Alan Turing", 4, "A+", "Mon / Wed 02:00 PM"));
        courseList.add(new Course("CS-320", "Database Systems", "Dr. Grace Hopper", 3, "B+", "Tue / Thu 09:30 AM"));
        courseList.add(new Course("CS-350", "Computer Networks", "Prof. Linus Torvalds", 3, "A", "Friday 10:00 AM"));
        courseList.add(new Course("SE-401", "Software Engineering", "Dr. Margaret Hamilton", 3, "A", "Wed / Fri 01:00 PM"));
        return courseList;
    }

    public static List<Course> getCourses() {
        return getCourseList();
    }
}
