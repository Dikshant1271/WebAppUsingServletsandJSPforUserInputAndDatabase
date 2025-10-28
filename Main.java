import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LoginSimulation login = new LoginSimulation();
        EmployeeDatabaseSimulation employee = new EmployeeDatabaseSimulation();
        StudentAttendanceSimulation attendance = new StudentAttendanceSimulation();

        int choice;
        do {
            System.out.println("\n=== Web Application Simulation Menu ===");
            System.out.println("1. User Login");
            System.out.println("2. Display Employee Records");
            System.out.println("3. Student Attendance Portal");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    login.run();
                    break;
                case 2:
                    employee.run();
                    break;
                case 3:
                    attendance.run();
                    break;
                case 4:
                    System.out.println("Exiting the program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}

