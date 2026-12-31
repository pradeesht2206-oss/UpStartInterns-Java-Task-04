
import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    private static final String FILE_NAME = "students.txt";

    // Save student details to file
    public static void saveStudents(ArrayList<Student> students) {

        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {

            for (Student student : students) {

                writer.println(
                    student.getId() + "," +
                    student.getName() + "," +
                    student.getAge() + "," +
                    student.getCourse() + "," +
                    student.getMarks()
                );
            }

            System.out.println("Student data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving student data: " + e.getMessage());
        }
    }

    // Load student details from file
    public static ArrayList<Student> loadStudents() {

        ArrayList<Student> students = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return students;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 5) {

                    String id = data[0];
                    String name = data[1];
                    int age = Integer.parseInt(data[2]);
                    String course = data[3];
                    double marks = Double.parseDouble(data[4]);

                    Student student = new Student(id, name, age, course);
                    student.setMarks(marks);

                    students.add(student);
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading student data: " + e.getMessage());
        }

        return students;
    }
}
