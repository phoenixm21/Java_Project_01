import java.util.ArrayList;

public class Payroll {
    private ArrayList<Employee> allEmployees;
    //============================================================
    //Constructor
    public Payroll() {
        this.allEmployees = new ArrayList<>();
    }

    public void addEmployee(Employee e) {
        allEmployees.add(e);
    }

    public void calculateAndPrintAllSalaries() {
        System.out.println("Payroll Summary:");
        for (Employee e : allEmployees) {
            System.out.println(e.getName() + " → " + e.calculateSalary());
        }
    }

    public void searchEmployee(String keyword) {
        for (Employee e : allEmployees) {
            if (e.getName().equalsIgnoreCase(keyword) ||
                String.valueOf(e.getId()).equals(keyword)) {
                System.out.println("Found: " + e);
                return;
            }
        }
        System.out.println("No employee found with: " + keyword);
    }
}
