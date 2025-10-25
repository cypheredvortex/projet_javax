package controller;

import model.*;
import java.util.ArrayList;
import java.util.List;
import java.io.*;

public class AuthController {
    private static List<User> users = new ArrayList<>();

    static {
        loadUsers();
        if (users.isEmpty()) {
            users.add(new Administrator(1, "Admin", "User", "admin@agency.com", "admin123"));
            users.add(new TravelAgent(2, "Alice", "Agent", "agent@agency.com", "agent123"));
            users.add(new Client(3, "Bob", "Client", "client@agency.com", "client123"));
            saveUsers();
        }
    }

    public static User authenticate(String email, String password) {
        for (User user : users) {
            if (user.authenticate(email, password)) {
                return user;
            }
        }
        return null;
    }

    public static List<User> getUsers() {
        return users;
    }

    public static void saveUsers() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("users.dat"))) {
            oos.writeObject(users);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static void loadUsers() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("users.dat"))) {
            users = (List<User>) ois.readObject();
        } catch (Exception e) {
            users = new ArrayList<>();
        }
    }
} 