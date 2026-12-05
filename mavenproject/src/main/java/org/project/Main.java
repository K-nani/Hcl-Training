package org.project;

import org.project.model.Student;
import org.project.service.StudentService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = Double.parseDouble(sc.nextLine());

                    if (marks < 0 || marks > 100) {
                        System.out.println("Marks must be between 0 and 100.");
                        break;
                    }

                    Student student =
                            new Student(id, name, dept, marks);

                    service.addStudent(student);
                    break;

                case 2:
                    service.displayStudents();
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    int searchId = Integer.parseInt(sc.nextLine());

                    Student found = service.searchStudent(searchId);

                    if (found != null) {
                        found.displayStudent();
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Student ID: ");
                    int updateId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Department: ");
                    String newDept = sc.nextLine();

                    System.out.print("Enter New Marks: ");
                    double newMarks = Double.parseDouble(sc.nextLine());

                    if (newMarks < 0 || newMarks > 100) {
                        System.out.println("Invalid marks!");
                        break;
                    }

                    service.updateStudent(
                            updateId, newName, newDept, newMarks
                    );
                    break;

                case 5:
                    System.out.print("Enter Student ID: ");
                    int deleteId = Integer.parseInt(sc.nextLine());

                    service.deleteStudent(deleteId);
                    break;

                case 6:
                    System.out.println("Thank you for using the application!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
