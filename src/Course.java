// Course.java
public abstract class Course {

    protected String courseName;

    public Course(String courseName) {
        this.courseName = courseName;
    }

    // Abstract method (Abstraction)
    public abstract String calculateGrade(int marks);

    public void displayCourse() {
        System.out.println("Course: " + courseName);
    }
}
