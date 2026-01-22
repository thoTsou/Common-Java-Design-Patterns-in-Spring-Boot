package tt.patterns.playground.pattern.cor;

import org.springframework.stereotype.Component;
import tt.patterns.playground.dto.CommonApiResponse;

@Component
public class TeamLeadHandler extends EmployeeLeaveHandler {

    @Override
    protected boolean isEligibleToApprove(EmployeeLeaveRequest leaveRequest) {
        return leaveRequest.numberOfDays() <= 3;
    }

    @Override
    protected CommonApiResponse approveLeave(EmployeeLeaveRequest leaveRequest) {
        return new CommonApiResponse("approved from team lead");
    }

}
