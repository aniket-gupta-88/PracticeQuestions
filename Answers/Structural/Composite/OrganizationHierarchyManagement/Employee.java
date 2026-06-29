import java.util.Optional;

public class Employee implements OrganizationComponent {
    private final String employeeId;
    private final String name;
    private final String designation;
    private final double salary;

    public Employee(String employeeId, String name, String designation, double salary){
        this.employeeId = employeeId;
        this.name = name;
        this.designation = designation;
        this.salary = salary;
    }

    public String getEmployeeId() { return employeeId; }
    @Override public String getName() { return name; }
    @Override public double calculateSalary() { return salary; }
    @Override public int employeeCount() { return 1; } // A leaf is always exactly 1 employee

    @Override
    public void printHierarchy(String indentation) {
        System.out.println(indentation + "├── [Emp] " + name + " (" + designation + ") - ₹" + salary);
    }

    @Override
    public Optional<Employee> findEmployee(String employeeId) {
        if (this.employeeId.equalsIgnoreCase(employeeId)) {
            return Optional.of(this);
        }
        return Optional.empty();
    }
}