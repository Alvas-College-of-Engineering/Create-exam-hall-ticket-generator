public class Student {
    private String name;
    private String rollNumber;
    private String branch;
    private int semester;
    private String dob;

    public Student(String name, String rollNumber, String branch, int semester, String dob) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.branch = branch;
        this.semester = semester;
        this.dob = dob;
    }

    public String getName()       { return name; }
    public String getRollNumber() { return rollNumber; }
    public String getBranch()     { return branch; }
    public int getSemester()      { return semester; }
    public String getDob()        { return dob; }
}
