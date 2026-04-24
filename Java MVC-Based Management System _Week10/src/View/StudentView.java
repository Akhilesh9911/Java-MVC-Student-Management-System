package View;

import Model.Student;

import java.util.Scanner;

public class StudentView {
    Scanner sc = new Scanner(System.in);

    public int showMenu() {
        System.out.println("\n1. Add Student");
        System.out.println("2. View Student");
        System.out.println("3. View All");
        System.out.println("4. Delete Student");
        System.out.println("5. Exit");
        return sc.nextInt();
    }

    public Student getStudentInput() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        return new Student(id, name);
    }

    public int getStudentId() {
        System.out.print("Enter Student ID: ");
        return sc.nextInt();
    }

    public void displayStudent(Student s) {
        if (s == null) {
            System.out.println("Student not found!");
        } else {
            System.out.println("ID: " + s.getId());
            System.out.println("Name: " + s.getName());
        }
    }
}
