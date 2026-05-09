package backend;

import java.util.List;

public class HallTicketService {

    public String generateTicket(TicketData data) {
        if (data.name == null || data.name.trim().isEmpty())
            throw new IllegalArgumentException("Student name is required.");
        if (data.rollNumber == null || data.rollNumber.trim().isEmpty())
            throw new IllegalArgumentException("Roll number is required.");
        if (data.branch == null || data.branch.trim().isEmpty())
            throw new IllegalArgumentException("Branch is required.");
        if (data.dob == null || data.dob.trim().isEmpty())
            throw new IllegalArgumentException("Date of birth is required.");
        if (data.examTitle == null || data.examTitle.trim().isEmpty())
            throw new IllegalArgumentException("Exam title is required.");
        if (data.academicYear == null || data.academicYear.trim().isEmpty())
            throw new IllegalArgumentException("Academic year is required.");
        if (data.venue == null || data.venue.trim().isEmpty())
            throw new IllegalArgumentException("Venue is required.");
        if (data.subjects == null || data.subjects.isEmpty())
            throw new IllegalArgumentException("At least one subject is required.");

        return buildTicketText(data);
    }

    private String buildTicketText(TicketData d) {
        String border  = "=".repeat(65);
        String divider = "-".repeat(65);
        StringBuilder sb = new StringBuilder();

        sb.append(border).append("\n");
        sb.append(center(d.examTitle.toUpperCase(), 65)).append("\n");
        sb.append(String.format("%-30s %s%n", "Academic Year:", d.academicYear));
        sb.append(border).append("\n");

        sb.append(String.format("%-20s: %s%n", "Student Name",  d.name));
        sb.append(String.format("%-20s: %s%n", "Roll Number",   d.rollNumber));
        sb.append(String.format("%-20s: %s%n", "Branch",        d.branch));
        sb.append(String.format("%-20s: %d%n",  "Semester",      d.semester));
        sb.append(String.format("%-20s: %s%n", "Date of Birth", d.dob));

        sb.append(divider).append("\n");
        sb.append(String.format("%-10s %-25s %-12s %-8s %-6s%n",
                "Code", "Subject", "Date", "Time", "Hall"));
        sb.append(divider).append("\n");

        for (TicketData.SubjectData s : d.subjects) {
            sb.append(String.format("%-10s %-25s %-12s %-8s %-6d%n",
                    s.code, s.subjectName, s.date, s.time, s.hallNumber));
        }

        sb.append(divider).append("\n");
        sb.append(String.format("%-20s: %s%n", "Exam Venue", d.venue));
        sb.append(border).append("\n");
        sb.append("  INSTRUCTIONS:\n");
        sb.append("  1. Carry this hall ticket to every exam.\n");
        sb.append("  2. No electronic devices allowed in the hall.\n");
        sb.append("  3. Report 15 minutes before the exam starts.\n");
        sb.append(border).append("\n");

        return sb.toString();
    }

    private String center(String text, int width) {
        if (text.length() >= width) return text;
        int pad = (width - text.length()) / 2;
        return " ".repeat(pad) + text;
    }
}
