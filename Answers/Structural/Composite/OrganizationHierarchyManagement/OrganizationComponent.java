import java.util.Optional;

public interface OrganizationComponent {
    String getName();
    void printHierarchy(String indentation);
    double calculateSalary();
    int employeeCount();
    Optional<Employee> findEmployee(String employeeId);
}