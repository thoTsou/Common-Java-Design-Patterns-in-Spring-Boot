package tt.patterns.playground.pattern.factory;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor(access = AccessLevel.PROTECTED)
public enum EmployeeType {

    DEVELOPER("developerCreator"),

    BUSINESS_ANALYST("businessAnalystCreator");

    private final String employeeCreatorBeanName;

}
