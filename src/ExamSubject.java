public class ExamSubject {
    private String subjectCode;
    private String subjectName;
    private String date;
    private String time;
    private String venue;
    private int hallNumber;

    public ExamSubject(String subjectCode, String subjectName, String date, String time,
                       String venue, int hallNumber) {
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.date = date;
        this.time = time;
        this.venue = venue;
        this.hallNumber = hallNumber;
    }

    public String getSubjectCode() { return subjectCode; }
    public String getSubjectName() { return subjectName; }
    public String getDate()        { return date; }
    public String getTime()        { return time; }
    public String getVenue()       { return venue; }
    public int getHallNumber()     { return hallNumber; }
}
