package service;
import model.Course;
import repository.CourseRepository;
import exception.*;
import java.util.List;
public class CourseService {
    private CourseRepository repo = new CourseRepository();
    public void addCourse(Course course) {
        if(course.getCredits() <= 0)
            throw new InvalidInputException("Credits must be > 0");
        repo.create(course);
    }
    public List<Course> getAllCourses() {
        return repo.getAll();
    }
    public Course getCourseById(int id) {
        return repo.getById(id);
    }
    public void updateCourse(int id, Course course) {
        if(course.getCredits() <= 0)
            throw new InvalidInputException("Credits must be > 0");
        repo.update(id, course);
    }
    public void deleteCourse(int id) {
        repo.delete(id);
    }
}