package Repository;

import Model.Student;

import java.util.*;

public class StudentRepository {
    private Map<Integer, Student> database = new HashMap<>();

    public void addStudent(Student student) {
        database.put(student.getId(), student);
    }

    public Student getStudent(int id) {
        return database.get(id);
    }

    public Collection<Student> getAllStudents() {
        return database.values();
    }

    public void deleteStudent(int id) {
        database.remove(id);
    }
}