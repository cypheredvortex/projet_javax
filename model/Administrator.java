package model;

import java.util.List;

public class Administrator extends User {
    public Administrator(int id, String name, String surname, String email, String password) {
        super(id, name, surname, email, password, "ADMIN");
    }

    public void addUser(List<User> users, User user) {
        users.add(user);
    }

    public void deleteUser(List<User> users, User user) {
        users.remove(user);
    }

    public void modifyUser(User user, String name, String surname, String email, String password, String role) {
        user.setName(name);
        user.setSurname(surname);
        user.setEmail(email);
        user.setPassword(password);
        user.setRole(role);
    }

    public void consultReport(List<Report> reports) {
    }
} 