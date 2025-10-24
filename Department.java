import java.util.ArrayList;

public class Department {
    private String name;
    private ArrayList<Employee> employees;
    //============================================================
    //Constructor
    public Department(String name) {
        this.name = name;
        this.employees = new ArrayList<>();
    }

    public void addEmployee(Employee e) {
        employees.add(e);
    }

    public Employee findEmployeeById(int id) {
        for (Employee e : employees) {
            if (e.getId() == id) return e;
        }
        return null;
    }

    public Employee findEmployeeByName(String name) {
        for (Employee e : employees) {
            if (e.getName().equalsIgnoreCase(name)) return e;
        }
        return null;
    }

    public void printAllSalaries() {
        for (Employee e : employees) {
            System.out.println(e.getName() + " → " + e.calculateSalary());
        }
    }

    public void showAllEmployees() {
        for (Employee e : employees) {
            System.out.println(e);
        }
    }

    public String getName() {
        return name;
    }
}
