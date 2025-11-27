package com.studentmanagement.service;

import com.studentmanagement.model.User;

import java.util.ArrayList;
import java.util.List;

public class UserService {
    private List<User> users = new ArrayList<>();

    public void setUsers(List<User> users) {
        this.users = (users == null) ? new ArrayList<>() : users;
    }

    public List<User> getUsers() { return users; }

    public void addUser(User user) { users.add(user); }

    public User findByUsername(String username) {
        for (User u : users) {
            if (u.getUsername().equalsIgnoreCase(username)) return u;
        }
        return null;
    }

    public User login(String username, String password) {
        User u = findByUsername(username);
        if (u != null && u.getPassword().equals(password)) {
            return u;
        }
        return null;
    }

    // Create default admin account if no users exist
    public void ensureDefaultAdmin() {
        if (users.isEmpty()) {
            User admin = new User("admin", "admin123", "ADMIN");
            users.add(admin);
            System.out.println("Default admin created: username=admin, password=admin123");
        }
    }

    public void deleteUser(String username) {
        users.removeIf(u -> u.getUsername().equalsIgnoreCase(username));
    }

    public boolean hasAnotherAdmin(String exceptUsername) {
        for (User u : users) {
            if (u.getRole().equals("ADMIN") &&
                    !u.getUsername().equalsIgnoreCase(exceptUsername)) {
                return true;
            }
        }
        return false;
    }
}
