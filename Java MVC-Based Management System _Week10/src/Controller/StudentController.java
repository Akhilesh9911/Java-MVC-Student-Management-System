package Controller;

import Model.Student;
import Service.StudentService;
import View.StudentView;

public class StudentController {
    private StudentService service;
    private StudentView view;

    public StudentController(StudentService service, StudentView view) {
        this.service = service;
        this.view = view;
    }

    public void start() {
        while (true) {
            int choice = view.showMenu();

            switch (choice) {
                case 1:
                    Student s = view.getStudentInput();
                    service.addStudent(s.getId(), s.getName());
                    break;

                case 2:
                    int id = view.getStudentId();
                    view.displayStudent(service.getStudent(id));
                    break;

                case 3:
                    service.showAllStudents();
                    break;

                case 4:
                    int delId = view.getStudentId();
                    service.deleteStudent(delId);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
