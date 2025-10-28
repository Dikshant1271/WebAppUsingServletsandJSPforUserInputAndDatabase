import java.util.Scanner;

public class LoginSimulation {
    public void run() {
        Scanner sc = new Scanner(System.in);
        String validUser = "admin";
        String validPass = "12345";

        System.out.print("Enter Username: ");
        String username = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (username.equals(validUser) && password.equals(validPass)) {
            System.out.println("Welcome, " + username + "! Login successful.");
        } else {
            System.out.println("Invalid credentials! Please try again.");
        }
        sc.close();
    }
}
