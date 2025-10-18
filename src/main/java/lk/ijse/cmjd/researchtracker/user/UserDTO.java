package lk.ijse.cmjd.researchtracker.user;
import java.io.Serializable;
import java.time.LocalDateTime;
public class UserDTO implements Serializable {
    private String id;
    private String username;
    private String password;
    private String fullName;
    private UserRole role;
    private LocalDateTime createdAt;
    public UserDTO() {}
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public UserRole getRole() { return role; }
    public void setRole(UserRole role) { this.role = role; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
