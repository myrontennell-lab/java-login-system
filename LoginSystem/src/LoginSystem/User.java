package LoginSystem;

public class User {

    private String username;
    private String passwordHash;
    private int failedAttempts;
    private long lockUntil;

    public User(String username, String password) {
        this.username = username;
        this.passwordHash = AuthSystem.hashPassword(password);
        this.failedAttempts = 0;
        this.lockUntil = 0;
    }

    public String getUsername() {
        return username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String hash) {
        this.passwordHash = hash;
    }

    public boolean isLocked() {
        return System.currentTimeMillis() < lockUntil;
    }

    public long getLockUntil() {
        return lockUntil;
    }

    public void recordFailedAttempt() {
        failedAttempts++;

        if (failedAttempts >= 3) {
            lockUntil = System.currentTimeMillis() + (30 * 60 * 1000);
            failedAttempts = 0;
            System.out.println("🚫 Account locked for 30 minutes.");
        } else {
            System.out.println("❌ Attempts left: " + (3 - failedAttempts));
        }
    }

    public void resetAttempts() {
        failedAttempts = 0;
    }

    public boolean checkPassword(String password) {
        return AuthSystem.hashPassword(password).equals(passwordHash);
    }
}