package SEAN_2412489.nonUser;

import java.io.Serializable;
import java.time.LocalDateTime;

public class UserAccount implements Serializable {
    private static final long serialVersionUID = 1L;

    private String userId;
    private String name;
    private String password;
    private String role;
    private boolean active;
    private int failedAttempts;
    private LocalDateTime lockedUntil;

    public UserAccount(String userId, String name, String password, String role, boolean active) {
        this.userId = userId;
        this.name = name;
        this.password = password;
        this.role = role;
        this.active = active;
        this.failedAttempts = 0;
        this.lockedUntil = null;
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getPassword() { return password; }
    public String getRole() { return role; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public int getFailedAttempts() { return failedAttempts; }
    public void setFailedAttempts(int failedAttempts) { this.failedAttempts = failedAttempts; }
    public LocalDateTime getLockedUntil() { return lockedUntil; }
    public void setLockedUntil(LocalDateTime lockedUntil) { this.lockedUntil = lockedUntil; }
}
