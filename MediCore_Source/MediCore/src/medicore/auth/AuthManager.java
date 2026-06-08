package medicore.auth;

import medicore.managers.FileManager;
import java.util.*;

public class AuthManager {
    private Map<String, User> users = new HashMap<>();
    private User currentUser = null;
    private static final String FILE = "data/users.dat";

    public AuthManager() {
        loadUsers();
        if (users.isEmpty()) seedDefaultUsers();
    }

    private void seedDefaultUsers() {
        users.put("admin", new User("admin", "admin123", User.Role.ADMIN));
        users.put("doctor1", new User("doctor1", "doc123", User.Role.DOCTOR, "D001"));
        users.put("receptionist", new User("receptionist", "rec123", User.Role.RECEPTIONIST));
        saveUsers();
    }

    public boolean login(String username, String password) {
        User user = users.get(username);
        if (user != null && user.getPassword().equals(password)) {
            currentUser = user;
            System.out.println("\n✅ Welcome, " + username + "! Role: " + user.getRole());
            return true;
        }
        System.out.println("❌ Invalid credentials.");
        return false;
    }

    public void logout() {
        System.out.println("👋 Logged out: " + currentUser.getUsername());
        currentUser = null;
    }

    public User getCurrentUser() { return currentUser; }

    public boolean isLoggedIn() { return currentUser != null; }

    public boolean hasRole(User.Role role) {
        return currentUser != null && currentUser.getRole() == role;
    }

    public boolean isAdminOrReceptionist() {
        return hasRole(User.Role.ADMIN) || hasRole(User.Role.RECEPTIONIST);
    }

    public void addUser(String username, String password, User.Role role) {
        if (users.containsKey(username)) {
            System.out.println("❌ Username already exists.");
            return;
        }
        users.put(username, new User(username, password, role));
        saveUsers();
        System.out.println("✅ User added: " + username);
    }

    public void changePassword(String username, String newPassword) {
        User user = users.get(username);
        if (user != null) {
            user.setPassword(newPassword);
            saveUsers();
            System.out.println("✅ Password updated.");
        } else {
            System.out.println("❌ User not found.");
        }
    }

    public void listUsers() {
        System.out.println("\n--- All Users ---");
        users.values().forEach(System.out::println);
    }

    @SuppressWarnings("unchecked")
    private void loadUsers() {
        Object data = FileManager.load(FILE);
        if (data instanceof Map) users = (Map<String, User>) data;
    }

    private void saveUsers() { FileManager.save(FILE, users); }
}
