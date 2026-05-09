package backend;

import java.util.List;

public class TicketData {
    // Student fields
    public String name;
    public String rollNumber;
    public String branch;
    public int semester;
    public String dob;

    // Exam fields
    public String examTitle;
    public String academicYear;
    public String venue;

    // Subjects
    public List<SubjectData> subjects;

    public static class SubjectData {
        public String code;
        public String subjectName;
        public String date;
        public String time;
        public int hallNumber;

        public SubjectData(String code, String subjectName, String date, String time, int hallNumber) {
            this.code = code;
            this.subjectName = subjectName;
            this.date = date;
            this.time = time;
            this.hallNumber = hallNumber;
        }
    }
}
