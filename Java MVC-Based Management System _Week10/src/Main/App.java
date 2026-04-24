package Main;

import Controller.StudentController;
import Repository.StudentRepository;
import Service.StudentService;
import View.StudentView;

public class App {
    public static void main(String[] args) {
        StudentRepository repo = new StudentRepository();
        StudentService service = new StudentService(repo);
        StudentView view = new StudentView();

        StudentController controller =
                new StudentController(service, view);

        controller.start();
    }
}
