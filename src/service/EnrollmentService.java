package service;
import model.Enrollment;
import model.Student;
import model.Course;
import repository.EnrollmentRepository;
import exception.DuplicateResourceException;
public class EnrollmentService {
    private EnrollmentRepository repo = new EnrollmentRepository();
    public void enroll(Student student, Course course) {
        if (repo.exists(student.getId(), course.getId())) {
            throw new DuplicateResourceException(
                    student.getName() + " is already enrolled in course " + course.getName()
            );
        }
        repo.create(new Enrollment(student, course));
        System.out.println(student.getName() + " successfully enrolled in " + course.getName());
    }
}