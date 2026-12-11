import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String DATA_FILE = "../students_data.csv";

    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        try {
            manager.loadFromCsv(DATA_FILE);
        } catch (IOException | InvalidMarksException e) {
            System.out.println("Notice: Starting with default dataset (" + e.getMessage() + ")");
        }

        if (manager.getAllStudents().isEmpty()) {
            seedSampleData(manager);
        }

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Student Grade & Attendance Tracker (Core Java) ===");
            System.out.println("1. View All Students");
            System.out.println("2. Add New Student");
            System.out.println("3. Search Student by ID");
            System.out.println("4. View Top Performers (Sorted by Average)");
            System.out.println("5. Save & Exit");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    for (Student s : manager.getAllStudents()) {
                        System.out.println(s);
                    }
                    break;
                case "2":
                    handleAddStudent(scanner, manager);
                    break;
                case "3":
                    System.out.print("Enter Student ID: ");
                    String id = scanner.nextLine().trim();
                    try {
                        Student found = manager.findById(id);
                        System.out.println(found);
                        System.out.println("Subject Marks: " + found.getSubjectMarks());
                    } catch (StudentNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case "4":
                    List<Student> ranked = manager.getStudentsRankedByAverage();
                    int rank = 1;
                    for (Student s : ranked) {
                        System.out.println("#" + rank++ + " " + s);
                    }
                    break;
                case "5":
                    try {
                        manager.saveToCsv(DATA_FILE);
                        System.out.println("Records saved to " + DATA_FILE + ". Exiting.");
                    } catch (IOException e) {
                        System.out.println("Failed to save file: " + e.getMessage());
                    }
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1-5.");
            }
        }
        scanner.close();
    }

    private static void handleAddStudent(Scanner scanner, StudentManager manager) {
        try {
            System.out.print("Student ID (e.g., IT202705): ");
            String id = scanner.nextLine().trim();
            System.out.print("Full Name: ");
            String name = scanner.nextLine().trim();
            System.out.print("Department (e.g., IT, CSE): ");
            String dept = scanner.nextLine().trim();
            System.out.print("Attendance Percentage: ");
            double att = Double.parseDouble(scanner.nextLine().trim());

            Student student = new Student(id, name, dept, att);
            System.out.print("Java Marks (0-100): ");
            student.addOrUpdateMark("Java", Integer.parseInt(scanner.nextLine().trim()));
            System.out.print("SQL Marks (0-100): ");
            student.addOrUpdateMark("SQL", Integer.parseInt(scanner.nextLine().trim()));
            System.out.print("DSA Marks (0-100): ");
            student.addOrUpdateMark("DSA", Integer.parseInt(scanner.nextLine().trim()));

            manager.addStudent(student);
            System.out.println("Student added successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid numeric input. Please enter valid numbers.");
        } catch (InvalidMarksException e) {
            System.out.println("Validation Error: " + e.getMessage());
        }
    }

    private static void seedSampleData(StudentManager manager) {
        try {
            Student s1 = new Student("IT202701", "Aarav Sharma", "IT", 88.5);
            s1.addOrUpdateMark("Java", 86);
            s1.addOrUpdateMark("SQL", 91);
            s1.addOrUpdateMark("DSA", 84);

            Student s2 = new Student("IT202702", "Priya Verma", "IT", 92.0);
            s2.addOrUpdateMark("Java", 94);
            s2.addOrUpdateMark("SQL", 89);
            s2.addOrUpdateMark("DSA", 92);

            Student s3 = new Student("CS202703", "Rohan Das", "CSE", 71.0);
            s3.addOrUpdateMark("Java", 74);
            s3.addOrUpdateMark("SQL", 78);
            s3.addOrUpdateMark("DSA", 69);

            manager.addStudent(s1);
            manager.addStudent(s2);
            manager.addStudent(s3);
        } catch (InvalidMarksException ignored) {
        }
    }
}
