package medicore.auth;

import java.io.Serializable;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    public enum Role { ADMIN, DOCTOR, RECEPTIONIST }

    private String username;
    private String password;
    private Role role;
    private String associatedId; 

    public User(String username, String password, Role role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public User(String username, String password, Role role, String associatedId) {
        this(username, password, role);
        this.associatedId = associatedId;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public Role getRole() { return role; }
    public String getAssociatedId() { return associatedId; }

    public void setPassword(String password) { this.password = password; }

    @Override
    public String toString() {
        return String.format("User[username=%s, role=%s]", username, role);
    }
}
