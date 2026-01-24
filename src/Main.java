import model.BaseEntity;
import model.Student;
import model.Course;
import service.StudentService;
import service.CourseService;
import service.EnrollmentService;
import exception.*;
public class Main {
    public static void main(String[] args) {
        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();
        Student student = new Student(0, "Maksat", "maksat@mail.com");
        Course course = new Course(0, "OOP", 5);
        try {
            studentService.addStudent(student);
        } catch (DatabaseOperationException e) {
            System.out.println("Failed to create student: Student already exists");
        } catch (RuntimeException e) {
            System.out.println("Failed to create student: " + e.getMessage());
        }
        try {
            courseService.addCourse(course);
        } catch (DatabaseOperationException e) {
            System.out.println("Failed to create course: Course already exists");
        } catch (RuntimeException e) {
            System.out.println("Failed to create course: " + e.getMessage());
        }
        Student savedStudent = studentService.getAllStudents().get(0);
        Course savedCourse = courseService.getAllCourses().get(0);
        BaseEntity e1 = savedStudent;
        BaseEntity e2 = savedCourse;
        e1.displayInfo();
        e2.displayInfo();
        try {
            enrollmentService.enroll(savedStudent, savedCourse);
        } catch (DuplicateResourceException e) {
            System.out.println("Failed to enroll student: " + savedStudent.getName()
                    + " is already enrolled in course " + savedCourse.getName());
        }
    }
}