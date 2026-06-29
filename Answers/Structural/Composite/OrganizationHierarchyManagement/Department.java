// Department.java
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Department implements OrganizationComponent {
    private final String departmentName;
    private final List<OrganizationComponent> children;

    public Department(String departmentName) {
        this.departmentName = departmentName;
        this.children = new ArrayList<>();
    }

    // Composite structural management operations
    public void add(OrganizationComponent component) {
        if (component != null) {
            children.add(component);
        }
    }

    public void remove(OrganizationComponent component) {
        children.remove(component);
    }

    @Override
    public String getName() { return departmentName; }

    @Override
    public double calculateSalary() {
        // Recursively sum up salaries across all child components
        return children.stream()
                .mapToDouble(OrganizationComponent::calculateSalary)
                .sum();
    }

    @Override
    public int employeeCount() {
        // Recursively roll up headcount totals across all child elements
        return children.stream()
                .mapToInt(OrganizationComponent::employeeCount)
                .sum();
    }

    @Override
    public void printHierarchy(String indentation) {
        System.out.println(indentation + "└── [Dept] " + departmentName);
        for (OrganizationComponent child : children) {
            // Pass down an augmented structural space buffer for nested clean visuals
            child.printHierarchy(indentation + "    ");
        }
    }

    @Override
    public Optional<Employee> findEmployee(String employeeId) {
        // Recursively inspect children until a match is found
        for (OrganizationComponent child : children) {
            Optional<Employee> match = child.findEmployee(employeeId);
            if (match.isPresent()) {
                return match;
            }
        }
        return Optional.empty();
    }
}