package tt.patterns.playground.pattern.cor;

import org.springframework.stereotype.Component;
import tt.patterns.playground.dto.CommonApiResponse;

@Component
public class ManagerHandler extends EmployeeLeaveHandler {

    @Override
    protected boolean isEligibleToApprove(EmployeeLeaveRequest leaveRequest) {
        return true;
    }

    @Override
    protected CommonApiResponse approveLeave(EmployeeLeaveRequest leaveRequest) {
        return new CommonApiResponse("approved from manager");
    }

}
