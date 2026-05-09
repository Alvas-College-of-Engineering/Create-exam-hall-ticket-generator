import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== EXAM HALL TICKET GENERATOR =====\n");

        // --- Collect student details ---
        System.out.print("Enter Student Name       : ");
        String name = sc.nextLine();

        System.out.print("Enter Roll Number        : ");
        String roll = sc.nextLine();

        System.out.print("Enter Branch             : ");
        String branch = sc.nextLine();

        System.out.print("Enter Semester           : ");
        int semester = Integer.parseInt(sc.nextLine().trim());

        System.out.print("Enter Date of Birth (DD/MM/YYYY): ");
        String dob = sc.nextLine();

        Student student = new Student(name, roll, branch, semester, dob);

        // --- Collect exam info ---
        System.out.print("\nEnter Exam Title         : ");
        String examTitle = sc.nextLine();

        System.out.print("Enter Academic Year      : ");
        String academicYear = sc.nextLine();

        System.out.print("Enter Exam Venue         : ");
        String venue = sc.nextLine();

        System.out.print("How many subjects?       : ");
        int count = Integer.parseInt(sc.nextLine().trim());

        List<ExamSubject> subjects = new ArrayList<>();

        for (int i = 1; i <= count; i++) {
            System.out.println("\n--- Subject " + i + " ---");

            System.out.print("Subject Code  : ");
            String code = sc.nextLine();

            System.out.print("Subject Name  : ");
            String subName = sc.nextLine();

            System.out.print("Exam Date (DD/MM/YYYY): ");
            String date = sc.nextLine();

            System.out.print("Exam Time (e.g. 10:00AM): ");
            String time = sc.nextLine();

            System.out.print("Hall Number   : ");
            int hall = Integer.parseInt(sc.nextLine().trim());

            subjects.add(new ExamSubject(code, subName, date, time, venue, hall));
        }

        // --- Generate and display hall ticket ---
        HallTicket ticket = new HallTicket(student, subjects, examTitle, academicYear);
        ticket.display();

        sc.close();
    }
}
