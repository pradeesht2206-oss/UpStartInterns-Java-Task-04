
public class Student extends Person {

    private String course;
    private double marks;

    public Student(String id, String name, int age, String course) {
        super(id, name, age);
        this.course = course;
        this.marks = 0.0;
    }

    public String getCourse() {
        return course;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid marks! Enter between 0 and 100.");
        }
    }

    @Override
    public void displayDetails() {
        System.out.println("Student ID : " + id);
        System.out.println("Name       : " + name);
        System.out.println("Age        : " + age);
        System.out.println("Course     : " + course);
        System.out.println("Marks      : " + marks);
    }
}
