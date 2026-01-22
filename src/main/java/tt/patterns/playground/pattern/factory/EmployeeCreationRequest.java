package tt.patterns.playground.pattern.factory;

public record EmployeeCreationRequest(
        EmployeeType employeeType,
        String employeeName
) {
}
