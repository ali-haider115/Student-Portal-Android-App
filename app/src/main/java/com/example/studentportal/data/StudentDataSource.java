package com.example.studentportal.data;

import com.example.studentportal.model.Assignment;
import com.example.studentportal.model.Course;

import java.util.ArrayList;
import java.util.List;

public class StudentDataSource {

    public static List<Course> getCourses() {
        return CourseData.getCourseList();
    }

    public static List<Assignment> getAssignments() {
        List<Assignment> assignments = new ArrayList<>();
        assignments.add(new Assignment("Mobile App UI Wireframes & Layouts", "CS-310", "Due: Friday, 11:59 PM", "Pending"));
        assignments.add(new Assignment("Database ER Diagram & Schema Design", "CS-320", "Due: Next Monday, 05:00 PM", "Pending"));
        assignments.add(new Assignment("B-Tree & Red-Black Tree Implementation", "CS-301", "Due: Nov 28, 11:59 PM", "Submitted"));
        assignments.add(new Assignment("Process Scheduling Simulation Script", "CS-304", "Due: Dec 02, 09:00 AM", "Submitted"));
        assignments.add(new Assignment("TCP/UDP Socket Programming Lab", "CS-350", "Due: Dec 05, 11:59 PM", "Pending"));
        return assignments;
    }
}
