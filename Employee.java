public abstract class Employee {
    protected String name;
    protected int id;
    protected double baseSalary;
    protected int leaveDaysTaken = 0;
    protected int maxLeaveDays = 20; // default

    public Employee(String name, int id, double baseSalary) {
        this.name = name;
        this.id = id;
        this.baseSalary = baseSalary;
    }

    // Abstract method to calculate salary (must be implemented by subclasses)
    public abstract double calculateSalary();

    // Leave request system
    public boolean requestLeave(int days) {
        if (leaveDaysTaken + days <= maxLeaveDays) {
            leaveDaysTaken += days;
            return true; // leave approved
        } else {
            return false; // leave rejected
        }
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Base Salary: " + baseSalary;
    }
}
