package tt.patterns.playground.pattern.factory;

public interface EmployeeCreator {

    Employee createEmployee(EmployeeCreationRequest employeeCreationRequest);

}
