
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentManagement manager = new StudentManagement();

        // Load previously saved student data
        manager.loadStudents(FileHandler.loadStudents());

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("     STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Enrol Student");
            System.out.println("2. Grade Student");
            System.out.println("3. Search Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Generate Student Report");
            System.out.println("6. Save Student Data");
            System.out.println("7. Exit");
            System.out.println("================================");
            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number!");
                sc.next();
                System.out.print("Enter your choice: ");
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    String id = sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    if (id.trim().isEmpty() ||
                        name.trim().isEmpty() ||
                        course.trim().isEmpty() ||
                        age <= 0) {

                        System.out.println("Invalid student details!");
                        break;
                    }

                    Student student = new Student(id, name, age, course);
                    manager.enrolStudent(student);
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    String gradeId = sc.nextLine();

                    System.out.print("Enter Marks (0-100): ");
                    double marks = sc.nextDouble();
                    sc.nextLine();

                    if (marks < 0 || marks > 100) {
                        System.out.println("Invalid marks!");
                    } else {
                        manager.gradeStudent(gradeId, marks);
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    String searchId = sc.nextLine();

                    Student found = manager.searchStudent(searchId);

                    if (found != null) {
                        System.out.println("\nStudent Found!");
                        found.displayDetails();
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:
                    manager.displayAllStudents();
                    break;

                case 5:
                    System.out.print("Enter Student ID: ");
                    String reportId = sc.nextLine();

                    manager.generateReport(reportId);
                    break;

                case 6:
                    FileHandler.saveStudents(manager.getStudents());
                    break;

                case 7:
                    FileHandler.saveStudents(manager.getStudents());
                    System.out.println("Thank you for using Student Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}
