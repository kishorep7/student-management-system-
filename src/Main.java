import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static StudentManager manager = new StudentManager();

    public static void main(String[] args) {

        while (true) {

            showMenu();

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println("Thank you for using Student Management System!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Display menu
    public static void showMenu() {

        System.out.println("\n=================================");
        System.out.println("     STUDENT MANAGEMENT SYSTEM");
        System.out.println("=================================");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.println("=================================");
    }

    // Add student
    public static void addStudent() {

        System.out.println("\n----- Add Student -----");

        int id = readInt("Enter Student ID: ");

        // Check duplicate ID
        if (manager.searchStudent(id) != null) {
            System.out.println("Student ID already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        int age = readInt("Enter Age: ");

        System.out.print("Enter Department: ");
        String department = scanner.nextLine();

        double marks = readDouble("Enter Marks: ");

        if (age <= 0) {
            System.out.println("Age must be greater than 0.");
            return;
        }

        if (marks < 0 || marks > 100) {
            System.out.println("Marks must be between 0 and 100.");
            return;
        }

        Student student = new Student(
                id,
                name,
                age,
                department,
                marks
        );

        manager.addStudent(student);
    }

    // View students
    public static void viewStudents() {

        System.out.println("\n----- All Students -----");

        manager.viewStudents();
    }

    // Search student
    public static void searchStudent() {

        System.out.println("\n----- Search Student -----");

        int id = readInt("Enter Student ID: ");

        Student student = manager.searchStudent(id);

        if (student != null) {
            student.displayStudent();
        } else {
            System.out.println("Student not found!");
        }
    }

    // Update student
    public static void updateStudent() {

        System.out.println("\n----- Update Student -----");

        int id = readInt("Enter Student ID: ");

        Student existingStudent = manager.searchStudent(id);

        if (existingStudent == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.print("Enter New Name: ");
        String name = scanner.nextLine();

        int age = readInt("Enter New Age: ");

        System.out.print("Enter New Department: ");
        String department = scanner.nextLine();

        double marks = readDouble("Enter New Marks: ");

        if (age <= 0 || marks < 0 || marks > 100) {
            System.out.println("Invalid data!");
            return;
        }

        boolean updated = manager.updateStudent(
                id,
                name,
                age,
                department,
                marks
        );

        if (updated) {
            System.out.println("Student updated successfully!");
        }
    }

    // Delete student
    public static void deleteStudent() {

        System.out.println("\n----- Delete Student -----");

        int id = readInt("Enter Student ID: ");

        Student student = manager.searchStudent(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.print("Are you sure? (yes/no): ");
        String answer = scanner.nextLine();

        if (answer.equalsIgnoreCase("yes")) {

            boolean deleted = manager.deleteStudent(id);

            if (deleted) {
                System.out.println("Student deleted successfully!");
            }

        } else {
            System.out.println("Delete cancelled.");
        }
    }

    // Read integer safely
    public static int readInt(String message) {

        while (true) {

            try {

                System.out.print(message);

                return Integer.parseInt(
                        scanner.nextLine()
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid number."
                );
            }
        }
    }

    // Read double safely
    public static double readDouble(String message) {

        while (true) {

            try {

                System.out.print(message);

                return Double.parseDouble(
                        scanner.nextLine()
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid number."
                );
            }
        }
    }
}