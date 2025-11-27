package com.studentmanagement.main;

import com.studentmanagement.model.Student;
import com.studentmanagement.model.Course;
import com.studentmanagement.model.User;
import com.studentmanagement.service.*;
import com.studentmanagement.util.InputUtil;

import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final FileStorageService studentStorage = new FileStorageService("students.txt");
    private static final CourseStorageService courseStorage = new CourseStorageService("courses.txt");
    private static final UserStorageService userStorage = new UserStorageService("users.txt");

    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final UserService userService = new UserService();

    public static void main(String[] args) {
        // Load data
        studentService.setStudents(studentStorage.loadStudents());
        courseService.setCourses(courseStorage.loadCourses());
        userService.setUsers(userStorage.loadUsers());
        userService.ensureDefaultAdmin();
        userStorage.saveUsers(userService.getUsers());

        // Save everything on shutdown
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            studentStorage.saveStudents(studentService.getAllStudents());
            courseStorage.saveCourses(courseService.getAllCourses());
            userStorage.saveUsers(userService.getUsers());
        }));

        // Login
        User currentUser = performLogin();
        System.out.println("\n✓ Logged in as: " + currentUser.getUsername() + " (" + currentUser.getRole() + ")");

        // Main loop with role-based menu
        while (true) {
            String role = currentUser.getRole();

            if (role.equals("ADMIN")) {
                handleAdminMenu();
            } else if (role.equals("FACULTY")) {
                handleFacultyMenu();
            } else if (role.equals("STUDENT")) {
                handleStudentMenu();
            } else {
                System.out.println("Unknown role. Exiting.");
                break;
            }
        }
    }

    // ---------- Authentication ----------

    private static User performLogin() {
        System.out.println("\n=== Student Management System ===");
        System.out.println("--- Login ---");
        while (true) {
            String username = InputUtil.readString("Username: ");
            String password = InputUtil.readString("Password: ");
            User user = userService.login(username, password);
            if (user != null) return user;
            System.out.println("✗ Invalid credentials. Try again.\n");
        }
    }

    // ---------- ADMIN Menu ----------

    private static void handleAdminMenu() {
        System.out.println("\n========== ADMIN MENU ==========");
        System.out.println("--- Student Management ---");
        System.out.println("1. View All Students");
        System.out.println("2. Add Student");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Search Student by ID");
        System.out.println("6. Search Student by Name");
        System.out.println("7. Sort Students by Name");
        System.out.println("8. Sort Students by ID");
        System.out.println("--- Course Management ---");
        System.out.println("9. Manage Courses");
        System.out.println("--- Reports ---");
        System.out.println("10. Students by Course");
        System.out.println("11. High Grade Students");
        System.out.println("12. Student Count");
        System.out.println("13. Courses with Enrolled Students");
        System.out.println("14. View Attendance & Grade History");
        System.out.println("--- User Management ---");
        System.out.println("15. Manage Users");
        System.out.println("0. Exit");
        System.out.println("================================");

        int choice = InputUtil.readInt("Select option: ", 0, 15);

        switch (choice) {
            case 1 -> viewStudents();
            case 2 -> addStudent();
            case 3 -> updateStudent();
            case 4 -> deleteStudent();
            case 5 -> searchById();
            case 6 -> searchByNamePartial();
            case 7 -> { studentService.sortByName(); System.out.println("✓ Sorted by name."); }
            case 8 -> { studentService.sortById(); System.out.println("✓ Sorted by ID."); }
            case 9 -> manageCourses();
            case 10 -> showStudentsByCourse();
            case 11 -> showHighGradeStudents();
            case 12 -> System.out.println("Total students: " + studentService.getStudentCount());
            case 13 -> showCoursesWithEnrolledStudents();
            case 14 -> viewAttendanceAndGradesHistory();
            case 15 -> manageUsers();
            case 0 -> {
                System.out.println("Exiting...");
                studentStorage.saveStudents(studentService.getAllStudents());
                courseStorage.saveCourses(courseService.getAllCourses());
                userStorage.saveUsers(userService.getUsers());
                System.exit(0);
            }
            default -> System.out.println("✗ Invalid option.");
        }
    }

    // ---------- FACULTY Menu ----------

    private static void handleFacultyMenu() {
        System.out.println("\n========== FACULTY MENU ==========");
        System.out.println("--- Student Management ---");
        System.out.println("1. View All Students");
        System.out.println("2. Add Student");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Search Student by ID");
        System.out.println("6. Search Student by Name");
        System.out.println("7. Sort Students by Name");
        System.out.println("8. Sort Students by ID");
        System.out.println("--- Course Management ---");
        System.out.println("9. Manage Courses");
        System.out.println("--- Reports ---");
        System.out.println("10. Students by Course");
        System.out.println("11. High Grade Students");
        System.out.println("12. Student Count");
        System.out.println("13. Courses with Enrolled Students");
        System.out.println("14. View Attendance & Grade History");
        System.out.println("0. Exit");
        System.out.println("==================================");

        int choice = InputUtil.readInt("Select option: ", 0, 14);

        switch (choice) {
            case 1 -> viewStudents();
            case 2 -> addStudent();
            case 3 -> updateStudent();
            case 4 -> deleteStudent();
            case 5 -> searchById();
            case 6 -> searchByNamePartial();
            case 7 -> { studentService.sortByName(); System.out.println("✓ Sorted by name."); }
            case 8 -> { studentService.sortById(); System.out.println("✓ Sorted by ID."); }
            case 9 -> manageCourses();
            case 10 -> showStudentsByCourse();
            case 11 -> showHighGradeStudents();
            case 12 -> System.out.println("Total students: " + studentService.getStudentCount());
            case 13 -> showCoursesWithEnrolledStudents();
            case 14 -> viewAttendanceAndGradesHistory();
            case 0 -> {
                System.out.println("Exiting...");
                studentStorage.saveStudents(studentService.getAllStudents());
                courseStorage.saveCourses(courseService.getAllCourses());
                userStorage.saveUsers(userService.getUsers());
                System.exit(0);
            }
            default -> System.out.println("✗ Invalid option.");
        }
    }

    // ---------- STUDENT Menu ----------

    private static void handleStudentMenu() {
        System.out.println("\n========== STUDENT MENU ==========");
        System.out.println("1. View All Students");
        System.out.println("2. Search Student by ID");
        System.out.println("3. Search Student by Name");
        System.out.println("--- Reports ---");
        System.out.println("4. Students by Course");
        System.out.println("5. High Grade Students");
        System.out.println("6. Student Count");
        System.out.println("7. Courses with Enrolled Students");
        System.out.println("8. View Attendance & Grade History");
        System.out.println("0. Exit");
        System.out.println("==================================");

        int choice = InputUtil.readInt("Select option: ", 0, 8);

        switch (choice) {
            case 1 -> viewStudents();
            case 2 -> searchById();
            case 3 -> searchByNamePartial();
            case 4 -> showStudentsByCourse();
            case 5 -> showHighGradeStudents();
            case 6 -> System.out.println("Total students: " + studentService.getStudentCount());
            case 7 -> showCoursesWithEnrolledStudents();
            case 8 -> viewAttendanceAndGradesHistory();
            case 0 -> {
                System.out.println("Exiting...");
                System.exit(0);
            }
            default -> System.out.println("✗ Invalid option.");
        }
    }

    // ---------- Manage Users (ADMIN only) ----------

    private static void manageUsers() {
        System.out.println("\n--- Manage Users (ADMIN) ---");
        System.out.println("a) List Users");
        System.out.println("b) Add User");
        System.out.println("c) Delete User");
        System.out.println("x) Back");
        char op = InputUtil.readString("Choose a/b/c/x: ").toLowerCase().charAt(0);

        switch (op) {
            case 'a' -> listUsers();
            case 'b' -> addUser();
            case 'c' -> deleteUser();
            case 'x' -> System.out.println("Back to main menu.");
            default -> System.out.println("✗ Invalid option.");
        }
        userStorage.saveUsers(userService.getUsers());
    }

    private static void listUsers() {
        List<User> all = userService.getUsers();
        if (all.isEmpty()) {
            System.out.println("No users.");
            return;
        }
        System.out.println("\n--- User List ---");
        for (User u : all) {
            System.out.println("• Username: " + u.getUsername() + ", Role: " + u.getRole());
        }
    }

    private static void addUser() {
        String username = InputUtil.readString("New username: ");
        if (userService.findByUsername(username) != null) {
            System.out.println("✗ Username already exists.");
            return;
        }
        String password = InputUtil.readString("New password: ");
        String role = InputUtil.readString("Role (ADMIN/FACULTY/STUDENT): ").toUpperCase();
        if (!role.equals("ADMIN") && !role.equals("FACULTY") && !role.equals("STUDENT")) {
            System.out.println("✗ Invalid role.");
            return;
        }
        userService.addUser(new User(username, password, role));
        System.out.println("✓ User added.");
    }

    private static void deleteUser() {
        String username = InputUtil.readString("Username to delete: ");
        User target = userService.findByUsername(username);
        if (target == null) {
            System.out.println("✗ User not found.");
            return;
        }
        if (target.getRole().equals("ADMIN") && !userService.hasAnotherAdmin(username)) {
            System.out.println("✗ Cannot delete the only ADMIN.");
            return;
        }
        String confirm = InputUtil.readString("Are you sure? (y/n): ").toLowerCase();
        if (!confirm.equals("y")) {
            System.out.println("Cancelled.");
            return;
        }
        userService.deleteUser(username);
        System.out.println("✓ User deleted.");
    }

    // ---------- Student/Course operations ----------

    private static List<Course> readCourseList() {
        List<Course> courses = new ArrayList<>();
        String input = InputUtil.readString("Course codes (comma separated, blank for none): ");
        if (!input.isEmpty()) {
            for (String raw : input.split(",")) {
                String code = raw.trim().toUpperCase();
                if (code.isEmpty()) continue;
                Course c = courseService.getCourseByCode(code);
                if (c != null) courses.add(c);
                else System.out.println("✗ Course not found: " + code);
            }
        }
        return courses;
    }

    private static void addStudent() {
        int id = InputUtil.readInt("ID: ", 1, Integer.MAX_VALUE);
        if (studentService.isDuplicateId(id)) {
            System.out.println("✗ ID already exists.");
            return;
        }
        String name = InputUtil.readName("Name: ");
        int age = InputUtil.readInt("Age: ", 1, 120);
        int attendance = InputUtil.readInt("Attendance (%): ", 0, 100);
        double grade = InputUtil.readInt("Grade (0-100): ", 0, 100);
        List<Course> courses = readCourseList();
        studentService.addStudent(new Student(id, name, age, courses, attendance, grade));
        studentStorage.saveStudents(studentService.getAllStudents());
        System.out.println("✓ Student added.");
    }

    private static void viewStudents() {
        List<Student> all = studentService.getAllStudents();
        if (all.isEmpty()) System.out.println("No students.");
        else {
            System.out.println("\n--- Student List ---");
            all.forEach(System.out::println);
        }
    }

    private static void searchById() {
        int id = InputUtil.readInt("ID: ", 1, Integer.MAX_VALUE);
        Student s = studentService.getStudentById(id);
        System.out.println(s == null ? "✗ Not found." : s);
    }

    private static void searchByNamePartial() {
        String part = InputUtil.readName("Name contains: ");
        List<Student> res = studentService.searchByPartialName(part);
        if (res.isEmpty()) System.out.println("No matches.");
        else res.forEach(System.out::println);
    }

    private static void updateStudent() {
        int id = InputUtil.readInt("ID to update: ", 1, Integer.MAX_VALUE);
        if (!studentService.isDuplicateId(id)) {
            System.out.println("✗ ID not found.");
            return;
        }
        String name = InputUtil.readName("New name: ");
        int age = InputUtil.readInt("New age: ", 1, 120);
        int attendance = InputUtil.readInt("New attendance (%): ", 0, 100);
        double grade = InputUtil.readInt("New grade (0-100): ", 0, 100);
        List<Course> courses = readCourseList();
        Student updated = new Student(id, name, age, courses, attendance, grade);
        studentService.updateStudent(id, updated);
        studentStorage.saveStudents(studentService.getAllStudents());
        System.out.println("✓ Updated.");
    }

    private static void deleteStudent() {
        int id = InputUtil.readInt("ID to delete: ", 1, Integer.MAX_VALUE);
        String confirm = InputUtil.readString("Are you sure? (y/n): ").toLowerCase();
        if (!confirm.equals("y")) {
            System.out.println("Cancelled.");
            return;
        }
        studentService.deleteStudent(id);
        studentStorage.saveStudents(studentService.getAllStudents());
        System.out.println("✓ Deleted (if existed).");
    }

    private static void manageCourses() {
        System.out.println("\n--- Course Management ---");
        System.out.println("a) Add Course");
        System.out.println("b) View Courses");
        System.out.println("c) Delete Course");
        System.out.println("x) Back");
        char op = InputUtil.readString("Choose a/b/c/x: ").toLowerCase().charAt(0);
        switch (op) {
            case 'a' -> {
                String code = InputUtil.readCourseCode("Code: ");
                if (courseService.getCourseByCode(code) != null) {
                    System.out.println("✗ Code already exists.");
                    return;
                }
                String name = InputUtil.readName("Name: ");
                courseService.addCourse(new Course(code, name));
                courseStorage.saveCourses(courseService.getAllCourses());
                System.out.println("✓ Course added.");
            }
            case 'b' -> {
                List<Course> all = courseService.getAllCourses();
                if (all.isEmpty()) System.out.println("No courses.");
                else {
                    System.out.println("\n--- Course List ---");
                    all.forEach(System.out::println);
                }
            }
            case 'c' -> {
                String code = InputUtil.readCourseCode("Code to delete: ");
                String confirm = InputUtil.readString("Are you sure? (y/n): ").toLowerCase();
                if (!confirm.equals("y")) {
                    System.out.println("Cancelled.");
                    return;
                }
                courseService.deleteCourse(code);
                courseStorage.saveCourses(courseService.getAllCourses());
                System.out.println("✓ Deleted (if existed).");
            }
            case 'x' -> System.out.println("Back to main menu.");
            default -> System.out.println("✗ Invalid.");
        }
    }

    private static void showStudentsByCourse() {
        String code = InputUtil.readCourseCode("Course code: ");
        Course c = courseService.getCourseByCode(code);
        if (c == null) {
            System.out.println("✗ Course not found.");
            return;
        }
        List<Student> enrolled = studentService.getStudentsByCourse(c);
        if (enrolled.isEmpty()) System.out.println("No enrolled students.");
        else {
            System.out.println("\n--- Students in " + c + " ---");
            enrolled.forEach(System.out::println);
        }
    }

    private static void showHighGradeStudents() {
        double t = InputUtil.readInt("Min grade: ", 0, 100);
        List<Student> high = studentService.getHighGradeStudents(t);
        if (high.isEmpty()) System.out.println("No students meet threshold.");
        else {
            System.out.println("\n--- High Grade Students (>=" + t + ") ---");
            high.forEach(System.out::println);
        }
    }

    private static void showCoursesWithEnrolledStudents() {
        List<Course> all = courseService.getAllCourses();
        if (all.isEmpty()) {
            System.out.println("No courses.");
            return;
        }
        System.out.println("\n--- Courses with Enrolled Students ---");
        for (Course c : all) {
            System.out.println("Course: " + c);
            List<Student> enrolled = studentService.getStudentsByCourse(c);
            if (enrolled.isEmpty()) System.out.println("  No students.");
            else for (Student s : enrolled)
                System.out.println("  - " + s.getName() + " (ID " + s.getId() + ")");
        }
    }

    private static void viewAttendanceAndGradesHistory() {
        int id = InputUtil.readInt("ID: ", 1, Integer.MAX_VALUE);
        Student s = studentService.getStudentById(id);
        if (s == null) {
            System.out.println("✗ Not found.");
            return;
        }
        System.out.println("\n--- History for " + s.getName() + " ---");
        System.out.println("Attendance history: " + s.getAttendanceHistory());
        System.out.println("Grade history: " + s.getGradeHistory());
    }
}
