import java.util.*;
public class Admin extends User {
    public Admin(String username, String password) { super(username, password); }
    public void unlock(User user) { user.unlock(); System.out.println("Account unlocked."); }
    public static void start() {
        List<User> users = Arrays.asList(new Admin("admin", "admin123"), new NormalUser("user", "user123"));
        try (Scanner input = new Scanner(System.in)) { while (input.hasNextLine()) {
            System.out.println("\n=== LOGIN GUARD ===\n1. Login\n2. Admin unlock\n3. Exit");
            String choice = input.nextLine().trim(); if (choice.equals("3")) break;
            if (!choice.equals("1") && !choice.equals("2")) { System.out.println("Select 1, 2, or 3."); continue; }
            User user = NormalUser.loginWithRetry(users, input); if (user == null) continue;
            if (choice.equals("2") && user instanceof Admin) {
                System.out.println("Username to unlock:");
                try { ((Admin) user).unlock(User.find(users, input.nextLine().trim())); }
                catch (LoginException error) { System.out.println(error.getMessage()); }
            }
            else if (choice.equals("2")) System.out.println("Admin login required.");
        } }
    }
}
