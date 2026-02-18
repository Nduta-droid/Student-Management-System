// Student.java
public class Student extends Course {

    // Encapsulation (private variables)
    private int studentId;
    private String studentName;
    private int marks;

    public Student(int studentId, String studentName, String courseName, int marks) {
        super(courseName);
        this.studentId = studentId;
        this.studentName = studentName;
        this.marks = marks;
    }

    // Getters and Setters
    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    // Implement abstract method
    @Override
    public String calculateGrade(int marks) {
        if (marks >= 70) return "A";
        else if (marks >= 60) return "B";
        else if (marks >= 50) return "C";
        else if (marks >= 40) return "D";
        else return "F";
    }

    // Polymorphism
    public void displayDetails() {
        System.out.println("\n--- Student Details ---");
        System.out.println("ID: " + studentId);
        System.out.println("Name: " + studentName);
        displayCourse();
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + calculateGrade(marks));
    }
}
