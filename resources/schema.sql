CREATE TABLE IF NOT EXISTS students (
    id SERIAL PRIMARY KEY, name VARCHAR(100) NOT NULL, email VARCHAR(100) NOT NULL UNIQUE
    );
CREATE TABLE IF NOT EXISTS courses (
    id SERIAL PRIMARY KEY, name VARCHAR(100) NOT NULL, credits INT NOT NULL
    );
CREATE TABLE IF NOT EXISTS enrollments (
    id SERIAL PRIMARY KEY, student_id INT NOT NULL REFERENCES students(id), course_id INT NOT NULL REFERENCES courses(id), UNIQUE(student_id, course_id)
    );