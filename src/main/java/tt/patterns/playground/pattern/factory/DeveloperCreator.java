package tt.patterns.playground.pattern.factory;

import org.springframework.stereotype.Component;

@Component("developerCreator")
public class DeveloperCreator implements EmployeeCreator {

    @Override
    public Employee createEmployee(EmployeeCreationRequest employeeCreationRequest) {
        return new Developer(
                employeeCreationRequest.employeeType(),
                employeeCreationRequest.employeeName()
        );
    }

}
