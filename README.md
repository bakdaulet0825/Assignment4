OOP Documentation
Abstract class BaseEntity with id, name, abstract methods getEntityType() and getSummary(), concrete method displayInfo().
Subclasses: Student (implements Validatable) and Course (implements PricedItem).
Composition: Enrollment contains Student and Course.
Polymorphism: BaseEntity e = savedStudent; e.displayInfo();.
Interfaces usage: Student.validate(), Course.calculatePrice(). 
Database & API Instructions
PostgreSQL tables:
students (id PK, name, email UNIQUE)
courses (id PK, name, credits > 0)
enrollments (id PK, student_id FK, course_id FK, UNIQUE(student_id, course_id))
Sample SQL inserts:
INSERT INTO students(name, email) VALUES('Maksat', 'maksat@mail.com');
INSERT INTO courses(name, credits) VALUES('OOP', 5);
INSERT INTO enrollments(student_id, course_id) VALUES(1, 1);
To run:
# Make sure PostgreSQL is running and database student_course exists.
javac -cp . Main.java
java -cp . Main
Screenshot
run.png — demonstrates creating students and courses, polymorphic method calls, enrollment, and exception handling when trying to enroll the same student twice.
Reflection
Learned to implement JDBC CRUD operations with PreparedStatement.
Applied OOP principles: abstract classes, inheritance, interfaces, composition, and polymorphism.
Enforced validation and business rules in the service layer.
Handled exceptions with a custom hierarchy (InvalidInputException, DuplicateResourceException, ResourceNotFoundException, DatabaseOperationException).
Structured project using a multi-layer architecture (Controller → Service → Repository), separating concerns and maintaining clean code.