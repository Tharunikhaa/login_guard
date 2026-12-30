import java.util.List;
import java.util.Scanner;
public class NormalUser extends User {
    public NormalUser(String username, String password) { super(username, password); }
    static User loginWithRetry(List<User> users, Scanner input) {
        while (true) {
            System.out.println("Username (press Enter to skip):");
            String name = input.nextLine().trim(); if (name.isEmpty()) return null;
            User user = null;
            try {
                user = User.find(users, name);
                System.out.println("Password:");
                user.login(input.nextLine());
                System.out.println("Login successful."); return user;
            } catch (LoginException error) {
                System.out.println(error.getMessage());
                if (user != null && user.isLocked()) return null;
            }
        }
    }
}
