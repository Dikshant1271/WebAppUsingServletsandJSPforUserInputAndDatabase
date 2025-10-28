import java.util.*;

class Employee {
    int empId;
    String name;
    double salary;

    Employee(int empId, String name, double salary) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
    }
}

public class EmployeeDatabaseSimulation {
    private List<Employee> employees = new ArrayList<>();

    public EmployeeDatabaseSimulation() {
        employees.add(new Employee(101, "Alice", 55000));
        employees.add(new Employee(102, "Bob", 48000));
        employees.add(new Employee(103, "Charlie", 62000));
    }

    public void run() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\nEmployee Records:");
        System.out.println("ID\tName\t\tSalary");
        for (Employee e : employees) {
            System.out.println(e.empId + "\t" + e.name + "\t\t" + e.salary);
        }

        System.out.print("\nEnter Employee ID to search: ");
        int searchId = sc.nextInt();

        boolean found = false;
        for (Employee e : employees) {
            if (e.empId == searchId) {
                System.out.println("Employee Found: " + e.name + " | Salary: " + e.salary);
                found = true;
                break;
            }
        }

        if (!found)
            System.out.println("Employee ID not found.");

        sc.close();
    }
}
