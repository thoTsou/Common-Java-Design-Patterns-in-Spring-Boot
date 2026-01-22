package tt.patterns.playground.pattern.factory;

import lombok.RequiredArgsConstructor;
import lombok.ToString;

@RequiredArgsConstructor
@ToString
public abstract class Employee {
    private final EmployeeType type;
    private final String name;
}
