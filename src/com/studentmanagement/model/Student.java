package com.studentmanagement.model;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private int id;
    private String name;
    private int age;
    private List<Course> courses;
    private List<Integer> attendanceHistory;
    private List<Double> gradeHistory;

    public Student() {
        this.courses = new ArrayList<>();
        this.attendanceHistory = new ArrayList<>();
        this.gradeHistory = new ArrayList<>();
    }

    public Student(int id, String name, int age, List<Course> courses, int attendance, double grade) {
        this();
        this.id = id;
        this.name = name;
        this.age = age;
        if (courses != null) {
            this.courses.addAll(courses);
        }
        this.attendanceHistory.add(attendance);
        this.gradeHistory.add(grade);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public List<Course> getCourses() { return courses; }
    public List<Integer> getAttendanceHistory() { return attendanceHistory; }
    public List<Double> getGradeHistory() { return gradeHistory; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setCourses(List<Course> courses) {
        this.courses.clear();
        if (courses != null) this.courses.addAll(courses);
    }

    public void addAttendance(int attendance) {
        attendanceHistory.add(attendance);
    }

    public void addGrade(double grade) {
        gradeHistory.add(grade);
    }

    public int getCurrentAttendance() {
        return attendanceHistory.isEmpty() ? 0 : attendanceHistory.get(attendanceHistory.size() - 1);
    }

    public double getCurrentGrade() {
        return gradeHistory.isEmpty() ? 0.0 : gradeHistory.get(gradeHistory.size() - 1);
    }

    @Override
    public String toString() {
        StringBuilder courseNames = new StringBuilder();
        for (Course c : courses) {
            courseNames.append(c.toString()).append("; ");
        }
        return "Student{id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", courses=[" + courseNames.toString().trim() + "]" +
                ", currentAttendance=" + getCurrentAttendance() + "%" +
                ", currentGrade=" + String.format("%.2f", getCurrentGrade()) +
                '}';
    }
}
