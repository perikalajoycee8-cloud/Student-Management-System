import java.util.*;

class Student {
    String name;
    int rollNumber;
    int[] marks = new int[5];

    Student(String name, int rollNumber, int[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    // Calculate total marks
    int calculateTotal() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return total;
    }

    // Calculate percentage
    double calculatePercentage() {
        return calculateTotal() / 5.0;
    }

    // Calculate grade
    String calculateGrade() {
        double percentage = calculatePercentage();

        if (percentage >= 90)
            return "A";
        else if (percentage >= 75)
            return "B";
        else if (percentage >= 60)
            return "C";
        else if (percentage >= 50)
            return "D";
        else
            return "F";
    }
}

public class StudentManagement {

    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    // Read integer safely
    static int readInteger(String message) {
        while (true) {
            System.out.print(message);

            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } else {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine();
            }
        }
    }

    // Check duplicate roll number
    static boolean isDuplicate(int rollNumber) {
        for (Student student : students) {
            if (student.rollNumber == rollNumber) {
                return true;
            }
        }
        return false;
    }

    // Add student
    static void addStudent() {

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        int rollNumber;

        while (true) {
            rollNumber = readInteger("Enter Roll Number: ");

            if (isDuplicate(rollNumber)) {
                System.out.println("Duplicate Roll Number! Try again.");
            } else {
                break;
            }
        }

        int[] marks = new int[5];

        for (int i = 0; i < 5; i++) {
            while (true) {
                marks[i] = readInteger("Enter marks for Subject " + (i + 1) + ": ");

                if (marks[i] >= 0 && marks[i] <= 100) {
                    break;
                } else {
                    System.out.println("Marks must be between 0 and 100.");
                }
            }
        }

        students.add(new Student(name, rollNumber, marks));

        System.out.println("Student added successfully!");
    }

    // Display student report
    static void displayReport() {

        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("\n---------------- STUDENT REPORT ----------------");

        System.out.printf("%-15s %-10s %-10s %-12s %-10s%n",
                "Name", "Roll No", "Total", "Percentage", "Grade");

        System.out.println("-------------------------------------------------");

        for (Student student : students) {
            System.out.printf("%-15s %-10d %-10d %-12.2f %-10s%n",
                    student.name,
                    student.rollNumber,
                    student.calculateTotal(),
                    student.calculatePercentage(),
                    student.calculateGrade());
        }
    }

    // Find class topper
    static void findTopper() {

        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        Student topper = students.get(0);

        for (Student student : students) {
            if (student.calculateTotal() > topper.calculateTotal()) {
                topper = student;
            }
        }

        System.out.println("\n----------- CLASS TOPPER -----------");
        System.out.println("Name: " + topper.name);
        System.out.println("Roll Number: " + topper.rollNumber);
        System.out.println("Total Marks: " + topper.calculateTotal());
        System.out.println("Percentage: " + topper.calculatePercentage());
        System.out.println("Grade: " + topper.calculateGrade());
    }

    // Search student by roll number
    static void searchStudent() {

        int rollNumber = readInteger("Enter Roll Number to Search: ");

        for (Student student : students) {

            if (student.rollNumber == rollNumber) {

                System.out.println("\nStudent Found!");
                System.out.println("Name: " + student.name);
                System.out.println("Roll Number: " + student.rollNumber);
                System.out.println("Total: " + student.calculateTotal());
                System.out.println("Percentage: " + student.calculatePercentage());
                System.out.println("Grade: " + student.calculateGrade());

                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Main method
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== STUDENT MARKS MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Student Report");
            System.out.println("3. Find Class Topper");
            System.out.println("4. Search Student by Roll Number");
            System.out.println("5. Exit");

            int choice = readInteger("Enter your choice: ");

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayReport();
                    break;

                case 3:
                    findTopper();
                    break;

                case 4:
                    searchStudent();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}