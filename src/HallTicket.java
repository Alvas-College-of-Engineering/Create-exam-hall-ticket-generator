import java.util.List;

public class HallTicket {
    private Student student;
    private List<ExamSubject> subjects;
    private String examTitle;
    private String academicYear;

    public HallTicket(Student student, List<ExamSubject> subjects,
                      String examTitle, String academicYear) {
        this.student = student;
        this.subjects = subjects;
        this.examTitle = examTitle;
        this.academicYear = academicYear;
    }

    public void display() {
        String border  = "=".repeat(65);
        String divider = "-".repeat(65);

        System.out.println("\n" + border);
        System.out.printf("%40s%n", examTitle.toUpperCase());
        System.out.printf("%-30s %s%n", "Academic Year:", academicYear);
        System.out.println(border);

        System.out.printf("%-20s: %s%n", "Student Name",  student.getName());
        System.out.printf("%-20s: %s%n", "Roll Number",   student.getRollNumber());
        System.out.printf("%-20s: %s%n", "Branch",        student.getBranch());
        System.out.printf("%-20s: %d%n",  "Semester",      student.getSemester());
        System.out.printf("%-20s: %s%n", "Date of Birth", student.getDob());

        System.out.println(divider);
        System.out.printf("%-10s %-25s %-12s %-8s %-6s%n",
                "Code", "Subject", "Date", "Time", "Hall");
        System.out.println(divider);

        for (ExamSubject s : subjects) {
            System.out.printf("%-10s %-25s %-12s %-8s %-6d%n",
                    s.getSubjectCode(),
                    s.getSubjectName(),
                    s.getDate(),
                    s.getTime(),
                    s.getHallNumber());
        }

        System.out.println(divider);
        System.out.printf("%-20s: %s%n", "Exam Venue", subjects.get(0).getVenue());
        System.out.println(border);
        System.out.println("  INSTRUCTIONS:");
        System.out.println("  1. Carry this hall ticket to every exam.");
        System.out.println("  2. No electronic devices allowed in the hall.");
        System.out.println("  3. Report 15 minutes before the exam starts.");
        System.out.println(border + "\n");
    }
}
