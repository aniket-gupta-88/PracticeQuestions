import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        // 1. Build lowest-level Leaf Employees
        Employee alice = new Employee("E-101", "Alice", "Backend Engineer", 120000);
        Employee bob = new Employee("E-102", "Bob", "Principal Architect", 180000);
        Employee charlie = new Employee("E-103", "Charlie", "Frontend Developer", 95000);
        Employee david = new Employee("E-104", "David", "HR Lead", 80000);
        Employee eva = new Employee("E-105", "Eva", "Financial Controller", 110000);

        // 2. Assemble Branch Sub-Departments
        Department backendDept = new Department("Backend Engineering Sub-Branch");
        backendDept.add(alice);
        backendDept.add(bob);

        Department frontendDept = new Department("Frontend Engineering Sub-Branch");
        frontendDept.add(charlie);

        // 3. Assemble Top-Level Parent Departments
        Department engineering = new Department("Engineering Department");
        engineering.add(backendDept);
        engineering.add(frontendDept);

        Department hr = new Department("Human Resources");
        hr.add(david);

        Department finance = new Department("Finance");
        finance.add(eva);

        // 4. Assemble Root Global Headquarters Node
        Department headOffice = new Department("Global Head Office");
        headOffice.add(engineering);
        headOffice.add(hr);
        headOffice.add(finance);

        // 5. Execute Operations uniformly against different layout structural points
        System.out.println("--- Entire Organizational Structure Chart ---");
        headOffice.printHierarchy("");

        System.out.println("\n--- Metric Aggregations via Recursive Rollups ---");
        System.out.println("Total Corporate Salary Outflow: ₹" + headOffice.calculateSalary());
        System.out.println("Total Corporate Headcount: " + headOffice.employeeCount() + " employees");

        System.out.println("\n--- Isolated Sub-Tree Queries ---");
        System.out.println("Engineering Specific Budget: ₹" + engineering.calculateSalary());
        System.out.println("Engineering Headcount: " + engineering.employeeCount());

        // 6. Deep Search Traversal Verification
        System.out.println("\n--- Target ID Search Operation ---");
        String searchTargetId = "E-102";
        Optional<Employee> found = headOffice.findEmployee(searchTargetId);
        found.ifPresentOrElse(
                emp -> System.out.println("Found Match! ID: " + searchTargetId + " belongs to: " + emp.getName()),
                () -> System.out.println("Employee ID not located.")
        );
    }
}