package model;
import interfaces.Validatable;
import exception.InvalidInputException;
public class Student extends BaseEntity implements Validatable {
    private String email;
    public Student(int id, String name, String email) {
        super(id, name);
        this.email = email;
    }
    public String getEntityType() { return "Student"; }
    public String getSummary() {
        return name + " (" + email + ")";
    }
    public void validate() {
        if (name == null || name.isEmpty())
            throw new InvalidInputException("Name cannot be empty");
        if (email == null || !email.contains("@"))
            throw new InvalidInputException("Email invalid");
    }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}