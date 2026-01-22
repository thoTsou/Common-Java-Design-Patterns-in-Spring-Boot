package tt.patterns.playground.pattern.factory;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class EmployeeFactory {

    private final Map<String, EmployeeCreator> employeeCreators;

    public Employee create(EmployeeCreationRequest creationRequest) {
        EmployeeType employeeType = creationRequest.employeeType();

        return employeeCreators.get(employeeType.getEmployeeCreatorBeanName()).createEmployee(creationRequest);
    }

}
