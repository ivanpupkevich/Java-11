package model;

public class User {
    private int id;
    private String login;
    private String password;
    private String fullName;
    private String role;
    private String createdAt;

    public User() {}

    public User(int id, String login, String password, String fullName, String role, String createdAt) {
        this.id = id;
        this.login = login;
        this.password = password;
        this.fullName = fullName;
        this.role = role;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public boolean isAdmin() { return "admin".equals(role); }
    public boolean isCashier() { return "admin".equals(role) || "cashier".equals(role); }
    public boolean isUser() { return true; }
}