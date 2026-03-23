package LoginSystem;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.Date;

public class AuthSystem {

    private ArrayList<User> users;

    public AuthSystem() {
        users = new ArrayList<>();
        loadUsers();
    }

    // 🔐 SHA-256 HASH
    public static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = md.digest(password.getBytes());

            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }

            return hexString.toString();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // 📝 REGISTER
    public void register(String username, String password) {

        if (username.length() < 4) {
            System.out.println("Username must be at least 4 characters.");
            return;
        }

        if (password.length() < 6 || !password.matches(".*\\d.*")) {
            System.out.println("Password must be at least 6 characters and contain a number.");
            return;
        }

        for (User u : users) {
            if (u.getUsername().equals(username)) {
                System.out.println("Username already exists.");
                return;
            }
        }

        users.add(new User(username, password));
        saveUsers();

        System.out.println("✅ User registered!");
    }

    // 🔐 LOGIN
    public boolean login(String username, String password) {

        for (User u : users) {

            if (u.getUsername().equals(username)) {

                if (u.isLocked()) {
                    long remaining = (u.getLockUntil() - System.currentTimeMillis()) / 1000;
                    System.out.println("🔒 Locked. Try again in " + remaining + " seconds.");
                    logAttempt(username, false);
                    return false;
                }

                if (u.checkPassword(password)) {
                    u.resetAttempts();
                    logAttempt(username, true);
                    return true;

                } else {
                    u.recordFailedAttempt();
                    logAttempt(username, false);
                    return false;
                }
            }
        }

        System.out.println("User not found.");
        logAttempt(username, false);
        return false;
    }

    // 💾 SAVE USERS
    public void saveUsers() {
        try {
            FileWriter writer = new FileWriter("users.txt");

            for (User u : users) {
                writer.write(u.getUsername() + "," + u.getPasswordHash() + "\n");
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving users.");
        }
    }

    // 📂 LOAD USERS
    public void loadUsers() {
        try {
            File file = new File("users.txt");
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(",");

                String username = parts[0];
                String hash = parts[1];

                User user = new User(username, "");
                user.setPasswordHash(hash);

                users.add(user);
            }

            scanner.close();

        } catch (Exception e) {
            System.out.println("No existing users found.");
        }
    }

    // 📜 LOG ATTEMPTS
    public void logAttempt(String username, boolean success) {
        try {
            FileWriter writer = new FileWriter("log.txt", true);

            writer.write(username + " | " +
                    (success ? "SUCCESS" : "FAIL") +
                    " | " + new Date() + "\n");

            writer.close();

        } catch (IOException e) {
            System.out.println("Logging error.");
        }
    }

    // 👀 VIEW LOGS
    public void viewLogs() {
        try {
            File file = new File("log.txt");
            Scanner scanner = new Scanner(file);

            System.out.println("\n--- LOGIN LOGS ---");
            while (scanner.hasNextLine()) {
                System.out.println(scanner.nextLine());
            }

            scanner.close();

        } catch (Exception e) {
            System.out.println("No logs found.");
        }
    }
}