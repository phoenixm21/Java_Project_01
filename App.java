public class App {
    public static void main(String[] args) {
        // Create a Payroll system
        Payroll payroll = new Payroll();

        // Create a Department
        Department devDept = new Department("Development");

        // Create some Employees
        FullTimeEmployee e1 = new FullTimeEmployee("Alice", 101, 5000);
        FullTimeEmployee e2 = new FullTimeEmployee("Bob", 102, 4800);
        PartTimeEmployee e3 = new PartTimeEmployee("Charlie", 201, 20, 80);
        PartTimeEmployee e4 = new PartTimeEmployee("Diana", 202, 25, 60);

        // Add employees to the department
        devDept.addEmployee(e1);
        devDept.addEmployee(e2);
        devDept.addEmployee(e3);
        devDept.addEmployee(e4);

        // Add them also to the payroll system
        payroll.addEmployee(e1);
        payroll.addEmployee(e2);
        payroll.addEmployee(e3);
        payroll.addEmployee(e4);

        // Show all employees
        System.out.println("=== Department: " + devDept.getName() + " ===");
        devDept.showAllEmployees();

        // Calculate and print all salaries
        System.out.println("\n=== Payroll Summary ===");
        payroll.calculateAndPrintAllSalaries();

        // Demonstrate leave request
        System.out.println("\n=== Leave Requests ===");
        System.out.println(e1.getName() + " requested 5 days: " + (e1.requestLeave(5) ? "Approved" : "Denied"));
        System.out.println(e1.getName() + " requested 18 more days: " + (e1.requestLeave(18) ? "Approved" : "Denied"));

        // Search for employees
        System.out.println("\n=== Search Test ===");
        payroll.searchEmployee("Charlie");
        payroll.searchEmployee("999"); // nonexistent

        // Print only this department’s salary details
        System.out.println("\n=== Department Salary Details ===");
        devDept.printAllSalaries();
    }
}
