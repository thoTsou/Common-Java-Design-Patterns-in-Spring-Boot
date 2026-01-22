package tt.patterns.playground.pattern.factory;

import org.springframework.stereotype.Component;

@Component("businessAnalystCreator")
public class BusinessAnalystCreator implements EmployeeCreator {

    @Override
    public Employee createEmployee(EmployeeCreationRequest employeeCreationRequest) {
        return new BusinessAnalyst(
                employeeCreationRequest.employeeType(),
                employeeCreationRequest.employeeName()
        );
    }

}
