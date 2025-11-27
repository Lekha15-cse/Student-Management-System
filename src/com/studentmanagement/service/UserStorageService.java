package com.studentmanagement.service;

import com.studentmanagement.model.User;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class UserStorageService {
    private final String fileName;

    public UserStorageService(String fileName) {
        this.fileName = fileName;
        System.out.println("Users file path: " + new File(fileName).getAbsolutePath());
    }

    // Load users from file
    // Format per line: username,password,ROLE
    public List<User> loadUsers() {
        List<User> users = new ArrayList<>();
        File file = new File(fileName);

        if (!file.exists()) {
            System.out.println("No users file. Will bootstrap default admin.");
            return users;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] data = line.split(",");
                if (data.length == 3) {
                    String username = data[0].trim();
                    String password = data[1].trim();
                    String role = data[2].trim();
                    users.add(new User(username, password, role));
                } else {
                    System.out.println("Skipping invalid user data: " + line);
                }
            }
            System.out.println("Loaded " + users.size() + " users.");
        } catch (IOException e) {
            System.out.println("Error loading users: " + e.getMessage());
            e.printStackTrace();
        }
        return users;
    }

    // Save users to file
    public void saveUsers(List<User> users) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            for (User u : users) {
                String line = u.getUsername() + "," + u.getPassword() + "," + u.getRole();
                bw.write(line);
                bw.newLine();
            }
            System.out.println("Saved " + users.size() + " users.");
        } catch (IOException e) {
            System.out.println("Error saving users: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
