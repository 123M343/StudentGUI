package studentgui;

public class Student {
    private final String studentId;
    private final String firstName;
    private final String lastName;
    private final double score;
    private final String grade;

    public Student(String studentId, String firstName, String lastName, double score, String grade) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.score = score;
        this.grade = grade;
    }

    public String getStudentId() { return studentId; }
    public String getFirstName()  { return firstName; }
    public String getLastName()   { return lastName; }
    public double getScore()      { return score; }
    public String getGrade()      { return grade; }
}
