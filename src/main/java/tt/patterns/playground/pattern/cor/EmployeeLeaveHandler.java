package tt.patterns.playground.pattern.cor;

import lombok.Setter;
import tt.patterns.playground.dto.CommonApiResponse;

@Setter
public abstract class EmployeeLeaveHandler {

    protected EmployeeLeaveHandler nextHandler;

    // Template Method
    public CommonApiResponse handleLeaveRequest(EmployeeLeaveRequest leaveRequest) {
        if (isEligibleToApprove(leaveRequest)) {
            return approveLeave(leaveRequest);
        } else if (nextHandler != null) {
            return nextHandler.handleLeaveRequest(leaveRequest);
        } else {
            return new CommonApiResponse("no one can approve this leave request");
        }
    }

    protected abstract boolean isEligibleToApprove(EmployeeLeaveRequest leaveRequest);

    protected abstract CommonApiResponse approveLeave(EmployeeLeaveRequest leaveRequest);

}
