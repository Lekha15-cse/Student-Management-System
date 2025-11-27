package com.studentmanagement.service;

import com.studentmanagement.model.Student;
import com.studentmanagement.model.Course;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileStorageService {
    private final String fileName;

    public FileStorageService(String fileName) {
        this.fileName = fileName;
        System.out.println("Students file path: " + new File(fileName).getAbsolutePath());
    }

    // Format per line:
    // id,name,age,attendance,grade,COURSE1|COURSE2|
    public List<Student> loadStudents() {
        List<Student> students = new ArrayList<>();
        File f = new File(fileName);
        if (!f.exists()) {
            System.out.println("No existing students file. Starting empty.");
            return students;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length < 5) continue;

                int id = Integer.parseInt(data[0].trim());
                String name = data[1].trim();
                int age = Integer.parseInt(data[2].trim());
                int attendance = Integer.parseInt(data[3].trim());
                double grade = Double.parseDouble(data[4].trim());

                List<Course> courses = new ArrayList<>();
                if (data.length >= 6 && !data[5].trim().isEmpty()) {
                    String[] codes = data[5].split("\\|");
                    for (String c : codes) {
                        if (!c.trim().isEmpty()) {
                            courses.add(new Course(c.trim(), c.trim()));
                        }
                    }
                }

                students.add(new Student(id, name, age, courses, attendance, grade));
            }
            System.out.println("Loaded " + students.size() + " students.");
        } catch (Exception e) {
            System.out.println("Error loading students: " + e.getMessage());
            e.printStackTrace();
        }
        return students;
    }

    public void saveStudents(List<Student> students) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            for (Student s : students) {
                StringBuilder coursesStr = new StringBuilder();
                for (Course c : s.getCourses()) {
                    coursesStr.append(c.getCode()).append("|");
                }
                String line = s.getId() + "," +
                        s.getName() + "," +
                        s.getAge() + "," +
                        s.getCurrentAttendance() + "," +
                        s.getCurrentGrade() + "," +
                        coursesStr;
                bw.write(line);
                bw.newLine();
            }
            System.out.println("Saved " + students.size() + " students.");
        } catch (IOException e) {
            System.out.println("Error saving students: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
