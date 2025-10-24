public class FullTimeEmployee extends Employee {
    private double monthlySalary;
    //============================================================
    //Constructor
    public FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id, monthlySalary);
        this.monthlySalary = monthlySalary;
    }
    //============================================================
    //Methods
    @Override
    public double calculateSalary() {
        // Full-time employees get fixed monthly salary
        return monthlySalary;
    }

    @Override
    public String toString() {
        return "Full-Time Employee → " + super.toString() + ", Monthly Salary: " + monthlySalary;
    }
}
