package model;
import interfaces.PricedItem;
import exception.InvalidInputException;
public class Course extends BaseEntity implements PricedItem {
    private int credits;
    public Course(int id, String name, int credits) {
        super(id, name);
        this.credits = credits;
    }
    public String getEntityType() { return "Course"; }
    public String getSummary() {
        return name + " - " + credits + " credits";
    }
    public double calculatePrice() {
        return credits * 100.0; // например 100 за кредит
    }
    public int getCredits() { return credits; }
    public void setCredits(int credits) {
        if (credits <= 0) throw new InvalidInputException("Credits must be > 0");
        this.credits = credits;
    }
}