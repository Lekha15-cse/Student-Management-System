package com.studentmanagement.service;

import com.studentmanagement.model.Course;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CourseStorageService {
    private final String fileName;

    public CourseStorageService(String fileName) {
        this.fileName = fileName;
        System.out.println("Courses file path: " + new File(fileName).getAbsolutePath());
    }

    // line: code,name
    public List<Course> loadCourses() {
        List<Course> courses = new ArrayList<>();
        File f = new File(fileName);
        if (!f.exists()) {
            System.out.println("No existing courses file. Starting empty.");
            return courses;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length == 2) {
                    courses.add(new Course(data[0].trim(), data[1].trim()));
                }
            }
            System.out.println("Loaded " + courses.size() + " courses.");
        } catch (IOException e) {
            System.out.println("Error loading courses: " + e.getMessage());
            e.printStackTrace();
        }
        return courses;
    }

    public void saveCourses(List<Course> courses) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            for (Course c : courses) {
                bw.write(c.getCode() + "," + c.getName());
                bw.newLine();
            }
            System.out.println("Saved " + courses.size() + " courses.");
        } catch (IOException e) {
            System.out.println("Error saving courses: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
