package com.studentmanagement.service;

import com.studentmanagement.model.Student;
import com.studentmanagement.model.Course;

import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private List<Student> students = new ArrayList<>();

    public void setStudents(List<Student> students) {
        this.students = (students == null) ? new ArrayList<>() : students;
    }

    public List<Student> getAllStudents() { return students; }

    public void addStudent(Student student) { students.add(student); }

    public Student getStudentById(int id) {
        for (Student s : students) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    public boolean isDuplicateId(int id) {
        return getStudentById(id) != null;
    }

    public void updateStudent(int id, Student updated) {
        Student s = getStudentById(id);
        if (s != null) {
            s.setName(updated.getName());
            s.setAge(updated.getAge());
            s.setCourses(updated.getCourses());
            s.addAttendance(updated.getCurrentAttendance());
            s.addGrade(updated.getCurrentGrade());
        }
    }

    public void deleteStudent(int id) {
        students.removeIf(s -> s.getId() == id);
    }

    public List<Student> searchByPartialName(String partial) {
        List<Student> result = new ArrayList<>();
        String p = partial.toLowerCase();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(p)) {
                result.add(s);
            }
        }
        return result;
    }

    public void sortByName() {
        students.sort((a, b) -> a.getName().compareToIgnoreCase(b.getName()));
    }

    public void sortById() {
        students.sort((a, b) -> Integer.compare(a.getId(), b.getId()));
    }

    public List<Student> getStudentsByCourse(Course course) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getCourses().contains(course)) {
                result.add(s);
            }
        }
        return result;
    }

    public List<Student> getHighGradeStudents(double minGrade) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getCurrentGrade() >= minGrade) result.add(s);
        }
        return result;
    }

    public int getStudentCount() { return students.size(); }
}
