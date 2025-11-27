package com.studentmanagement.service;

import com.studentmanagement.model.Course;

import java.util.ArrayList;
import java.util.List;

public class CourseService {
    private List<Course> courses = new ArrayList<>();

    public void setCourses(List<Course> courses) {
        this.courses = (courses == null) ? new ArrayList<>() : courses;
    }

    public void addCourse(Course course) { courses.add(course); }

    public List<Course> getAllCourses() { return courses; }

    public Course getCourseByCode(String code) {
        for (Course c : courses) {
            if (c.getCode().equalsIgnoreCase(code)) return c;
        }
        return null;
    }

    public void deleteCourse(String code) {
        courses.removeIf(c -> c.getCode().equalsIgnoreCase(code));
    }
}
