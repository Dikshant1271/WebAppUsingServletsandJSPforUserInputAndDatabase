import java.util.*;

class Attendance {
    String studentId;
    String date;
    String status;

    Attendance(String studentId, String date, String status) {
        this.studentId = studentId;
        this.date = date;
        this.status = status;
    }
}

public class StudentAttendanceSimulation {
    private List<Attendance> attendanceList = new ArrayList<>();

    public void run() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student ID: ");
        String studentId = sc.nextLine();

        System.out.print("Enter Date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        System.out.print("Enter Status (Present/Absent): ");
        String status = sc.nextLine();

        attendanceList.add(new Attendance(studentId, date, status));
        System.out.println("\nAttendance saved successfully!");

        System.out.println("\nCurrent Attendance Records:");
        System.out.println("StudentID\tDate\t\tStatus");
        for (Attendance a : attendanceList) {
            System.out.println(a.studentId + "\t\t" + a.date + "\t" + a.status);
        }
        sc.close();
    }
}
