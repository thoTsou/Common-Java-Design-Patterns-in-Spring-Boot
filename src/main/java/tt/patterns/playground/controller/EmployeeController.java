package tt.patterns.playground.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tt.patterns.playground.dto.CommonApiResponse;
import tt.patterns.playground.pattern.cor.EmployeeLeaveHandler;
import tt.patterns.playground.pattern.cor.EmployeeLeaveRequest;
import tt.patterns.playground.pattern.factory.Employee;
import tt.patterns.playground.pattern.factory.EmployeeCreationRequest;
import tt.patterns.playground.pattern.factory.EmployeeFactory;

@RestController
@RequestMapping("/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeLeaveHandler employeeLeaveHandler;
    private final EmployeeFactory employeeFactory;

    // example API for Chain Of Responsibility Pattern
    @PostMapping("/leave")
    public ResponseEntity<CommonApiResponse> handleLeaveRequest(@RequestBody EmployeeLeaveRequest leaveRequest) {
        CommonApiResponse apiResponse = employeeLeaveHandler.handleLeaveRequest(leaveRequest);

        return ResponseEntity.ok(apiResponse);
    }

    // example API for Factory Pattern
    @PostMapping("/create")
    public ResponseEntity<CommonApiResponse> createEmployee(@RequestBody EmployeeCreationRequest employeeCreationRequest) {
        Employee newEmployee = employeeFactory.create(employeeCreationRequest);

        return ResponseEntity.ok(new CommonApiResponse(newEmployee.toString()));
    }

}
