package com.securelogin;

import java.io.*;
import java.util.*;

public class UserManager {
    private static final String FILE_NAME = "users.txt";
    private List<User> users = new ArrayList<>();

    public UserManager() {
        loadUsers();
    }

    private void loadUsers() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                User user = User.fromString(line);
                if (user != null) users.add(user);
            }
        } catch (IOException e) {
            System.out.println("[INFO] No existing user file found. A new one will be created.");
        }
    }

    private void saveUsers() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (User u : users) {
                bw.write(u.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Could not save users.");
        }
    }

    public void registerUser(String username, String password, String email) {
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                System.out.println("⚠️ Email already exists!");
                return;
            }
        }
        User newUser = new User(username, password, email);
        users.add(newUser);
        saveUsers();
        System.out.println("✅ Registration successful!");
    }

    // ✅ UPDATED: Login using EMAIL instead of USERNAME
    public User loginUser(String email, String password) {
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(email) && u.verifyPassword(password)) {
                return u;
            }
        }
        return null;
    }
}
