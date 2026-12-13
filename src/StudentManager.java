import java.io.*;
import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    private final String FILE_NAME = "student.dat";

    // Constructor
    public StudentManager() {
        loadStudents();
    }

    // Add student
    public void addStudent(Student student) {

        students.add(student);
        saveStudents();

        System.out.println("Student added successfully!");
    }

    // View all students
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : students) {
            student.displayStudent();
        }
    }

    // Search student
    public Student searchStudent(int id) {

        for (Student student : students) {

            if (student.getId() == id) {
                return student;
            }
        }

        return null;
    }

    // Update student
    public boolean updateStudent(
            int id,
            String name,
            int age,
            String department,
            double marks) {

        Student student = searchStudent(id);

        if (student == null) {
            return false;
        }

        student.setName(name);
        student.setAge(age);
        student.setDepartment(department);
        student.setMarks(marks);

        saveStudents();

        return true;
    }

    // Delete student
    public boolean deleteStudent(int id) {

        Student student = searchStudent(id);

        if (student == null) {
            return false;
        }

        students.remove(student);

        saveStudents();

        return true;
    }

    // Save students to file
    private void saveStudents() {

        try (ObjectOutputStream outputStream =
                     new ObjectOutputStream(
                             new FileOutputStream(FILE_NAME))) {

            outputStream.writeObject(students);
            System.out.println("Data saved successfully.");

        } catch (IOException e) {

            System.out.println(
                    "Error saving student data: "
                            + e.getMessage()
            );
        }
    }

    // Load students from file
    @SuppressWarnings("unchecked")
    private void loadStudents() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream inputStream =
                     new ObjectInputStream(
                             new FileInputStream(FILE_NAME))) {

            students =
                    (ArrayList<Student>) inputStream.readObject();

        } catch (IOException | ClassNotFoundException e) {

            System.out.println(
                    "Error loading student data: "
                            + e.getMessage()
            );
        }
    }
}