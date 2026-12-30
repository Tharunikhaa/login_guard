import java.util.List;
public abstract class User {
    private final String username, password;
    private int failedAttempts;
    private boolean locked;
    protected User(String username, String password) { this.username = username; this.password = password; }
    String username() { return username; }
    boolean isLocked() { return locked; }
    void login(String enteredPassword) throws LoginException {
        if (locked) throw new LoginException("Account is locked.");
        if (password.equals(enteredPassword)) { failedAttempts = 0; return; }
        if (++failedAttempts == 3) locked = true;
        throw new LoginException(locked ? "Locked after 3 wrong attempts." : "Incorrect password.");
    }
    void unlock() { failedAttempts = 0; locked = false; }
    static <T extends User> T find(List<T> users, String name) throws LoginException {
        for (T user : users) if (user.username().equals(name)) return user;
        throw new LoginException("User not found.");
    }
}
