package Service;

import Model.Student;
import Repository.StudentRepository;

public class StudentService {
    private StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public void addStudent(int id, String name) {
        if (name == null || name.isEmpty()) {
            System.out.println("Invalid name!");
            return;
        }
        repo.addStudent(new Student(id, name));
    }

    public Student getStudent(int id) {
        return repo.getStudent(id);
    }

    public void deleteStudent(int id) {
        repo.deleteStudent(id);
    }

    public void showAllStudents() {
        for (Student s : repo.getAllStudents()) {
            System.out.println(s.getId() + " - " + s.getName());
        }
    }
}