
import java.util.Scanner;

public class LoginApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        UserService userService = new UserService();

        System.out.println("===== USER LOGIN =====");

        System.out.print("Enter Username: ");
        String username = scanner.nextLine();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        User user = userService.login(username, password);

        if (user != null) {
            System.out.println("Login Successful!");
            System.out.println("Welcome, " + user.getFullName());
        } else {
            System.out.println("Login Failed!");
            System.out.println("Invalid username or password.");
        }

        scanner.close();
    }
}
