package service;
import model.Student;
import repository.StudentRepository;
import exception.*;
import java.util.List;
public class StudentService {
    private StudentRepository repo = new StudentRepository();
    public void addStudent(Student student) {
        student.validate();
        repo.create(student);
    }
    public List<Student> getAllStudents() {
        return repo.getAll();
    }
    public Student getStudentById(int id) {
        return repo.getById(id);
    }
    public void updateStudent(int id, Student student) {
        student.validate();
        repo.update(id, student);
    }
    public void deleteStudent(int id) {
        repo.delete(id);
    }
}