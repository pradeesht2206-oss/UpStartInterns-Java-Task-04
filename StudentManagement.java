
import java.util.ArrayList;

public class StudentManagement {

    private ArrayList<Student> students;

    public StudentManagement() {
        students = new ArrayList<>();
    }

    // Enrol a new student
    public void enrolStudent(Student student) {

        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(student.getId())) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        students.add(student);
        System.out.println("Student enrolled successfully!");
    }

    // Grade a student
    public void gradeStudent(String id, double marks) {

        Student student = searchStudent(id);

        if (student != null) {
            student.setMarks(marks);

            if (marks >= 0 && marks <= 100) {
                System.out.println("Marks updated successfully!");
            }
        } else {
            System.out.println("Student not found!");
        }
    }

    // Search student by ID
    public Student searchStudent(String id) {

        for (Student student : students) {
            if (student.getId().equalsIgnoreCase(id)) {
                return student;
            }
        }

        return null;
    }

    // Display all students
    public void displayAllStudents() {

        if (students.isEmpty()) {
            System.out.println("No students enrolled yet.");
            return;
        }

        for (Student student : students) {
            System.out.println("-------------------------");
            student.displayDetails();
        }
    }

    // Generate student report
    public void generateReport(String id) {

        Student student = searchStudent(id);

        if (student != null) {
            System.out.println("\n===== STUDENT REPORT =====");
            student.displayDetails();

            if (student.getMarks() >= 50) {
                System.out.println("Result     : PASS");
            } else {
                System.out.println("Result     : FAIL");
            }

        } else {
            System.out.println("Student not found!");
        }
    }

    // Return student list for file handling
    public ArrayList<Student> getStudents() {
        return students;
    }

    // Load students from file
    public void loadStudents(ArrayList<Student> loadedStudents) {
        students.clear();
        students.addAll(loadedStudents);
    }
}
