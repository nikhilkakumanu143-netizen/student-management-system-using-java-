import java.util.ArrayList;
import java.util.Scanner;

/**
 * StudentManager class - handles CRUD operations for students
 * Manages the collection of student records
 */
public class StudentManager {
    private ArrayList<Student> students;
    private Scanner scanner;

    // Constructor
    public StudentManager() {
        students = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    // Add a new student
    public void addStudent() {
        System.out.println("\n=== Add New Student ===");
        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();
        
        System.out.print("Enter Roll Number: ");
        String rollNumber = scanner.nextLine().trim();
        
        // Check if roll number already exists
        if (findStudentByRoll(rollNumber) != null) {
            System.out.println("Error: Roll number already exists!");
            return;
        }
        
        System.out.print("Enter Marks: ");
        double marks = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        
        Student student = new Student(name, rollNumber, marks);
        students.add(student);
        System.out.println("Student added successfully!");
    }

    // View all students
    public void viewStudents() {
        System.out.println("\n=== All Students ===");
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        
        System.out.println("---------------------------------------------------------");
        System.out.printf("%-15s %-20s %-10s%n", "Roll Number", "Name", "Marks");
        System.out.println("---------------------------------------------------------");
        
        for (Student student : students) {
            System.out.printf("%-15s %-20s %-10.2f%n",
                    student.getRollNumber(),
                    student.getName(),
                    student.getMarks());
        }
        System.out.println("---------------------------------------------------------");
        System.out.println("Total Students: " + students.size());
    }

    // Update a student record
    public void updateStudent() {
        System.out.println("\n=== Update Student ===");
        System.out.print("Enter Roll Number to update: ");
        String rollNumber = scanner.nextLine().trim();
        
        Student student = findStudentByRoll(rollNumber);
        if (student == null) {
            System.out.println("Error: Student not found!");
            return;
        }
        
        System.out.println("Current Details: " + student);
        System.out.println("\nEnter new details (press Enter to keep current value):");
        
        System.out.print("New Name [" + student.getName() + "]: ");
        String name = scanner.nextLine().trim();
        if (!name.isEmpty()) {
            student.setName(name);
        }
        
        System.out.print("New Marks [" + student.getMarks() + "]: ");
        String marksInput = scanner.nextLine().trim();
        if (!marksInput.isEmpty()) {
            try {
                double marks = Double.parseDouble(marksInput);
                student.setMarks(marks);
            } catch (NumberFormatException e) {
                System.out.println("Invalid marks format. Keeping current value.");
            }
        }
        
        System.out.println("Student updated successfully!");
    }

    // Delete a student record
    public void deleteStudent() {
        System.out.println("\n=== Delete Student ===");
        System.out.print("Enter Roll Number to delete: ");
        String rollNumber = scanner.nextLine().trim();
        
        Student student = findStudentByRoll(rollNumber);
        if (student == null) {
            System.out.println("Error: Student not found!");
            return;
        }
        
        students.remove(student);
        System.out.println("Student deleted successfully!");
    }

    // Search for a student by roll number
    public void searchStudent() {
        System.out.println("\n=== Search Student ===");
        System.out.print("Enter Roll Number to search: ");
        String rollNumber = scanner.nextLine().trim();
        
        Student student = findStudentByRoll(rollNumber);
        if (student == null) {
            System.out.println("Error: Student not found!");
            return;
        }
        
        System.out.println("Student Found:");
        System.out.println("---------------------------------------------------------");
        System.out.printf("%-15s %-20s %-10s%n", "Roll Number", "Name", "Marks");
        System.out.println("---------------------------------------------------------");
        System.out.printf("%-15s %-20s %-10.2f%n",
                student.getRollNumber(),
                student.getName(),
                student.getMarks());
        System.out.println("---------------------------------------------------------");
    }

    // Helper method to find student by roll number
    private Student findStudentByRoll(String rollNumber) {
        for (Student student : students) {
            if (student.getRollNumber().equalsIgnoreCase(rollNumber)) {
                return student;
            }
        }
        return null;
    }

    // Display menu
    public void displayMenu() {
        System.out.println("\n========== STUDENT MANAGEMENT SYSTEM ==========");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Search Student");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    // Main method to run the application
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        int choice;
        
        do {
            manager.displayMenu();
            choice = manager.scanner.nextInt();
            manager.scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    manager.addStudent();
                    break;
                case 2:
                    manager.viewStudents();
                    break;
                case 3:
                    manager.updateStudent();
                    break;
                case 4:
                    manager.deleteStudent();
                    break;
                case 5:
                    manager.searchStudent();
                    break;
                case 6:
                    System.out.println("Thank you for using Student Management System!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 6);
    }
}