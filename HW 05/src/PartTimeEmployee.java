public class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;
    //============================================================
    public PartTimeEmployee(String name, int id, double hourlyRate, int hoursWorked) {
        //Constructor
        super(name, id, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    //============================================================
    //Methods
    @Override
    public double calculateSalary() {
        // Part-time employees are paid based on hours worked
        return hourlyRate * hoursWorked;
    }

    @Override
    public String toString() {
        return "Part-Time Employee → " + super.toString() +
               ", Hourly Rate: " + hourlyRate +
               ", Hours Worked: " + hoursWorked;
    }
}
