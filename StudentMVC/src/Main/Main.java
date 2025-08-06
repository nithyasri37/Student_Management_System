package Main;

import java.util.Scanner;

import Controller.StudentController;
import Model.Student;
import View.StudentView;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentView view = new StudentView();
        StudentController controller = new StudentController(view);

        while (true) {
            System.out.println("\n========== Student Management Menu ==========");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student by Roll Number");
            System.out.println("3. Exit");
            System.out.print("Choose an option (1-3): ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    // Add Student
                    System.out.println("\nEnter Student Details:");
                    System.out.print("Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Roll Number: ");
                    String rollNo = scanner.nextLine();

                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    System.out.print("Phone Number: ");
                    String phone = scanner.nextLine();

                    Student student = new Student(name, rollNo, email, phone);
                    controller.addStudent(student);
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    // Search Student
                    System.out.print("\nEnter Roll Number to search: ");
                    String searchRollNo = scanner.nextLine();
                    controller.displayStudentByRollNo(searchRollNo);
                    break;

                case 3:
                    System.out.println("Exiting program. Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please select 1, 2, or 3.");
            }
        }
    }
}
