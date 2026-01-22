package tt.patterns.playground.pattern.strategy;

import org.springframework.stereotype.Component;
import tt.patterns.playground.dto.CommonApiResponse;

@Component
public class EmailNotification implements SendNotificationStrategy {

    @Override
    public boolean isApplicableForNotification(SendNotificationRequest sendNotificationRequest) {
        return NotificationType.EMAIL.equals(sendNotificationRequest.notificationType());
    }

    @Override
    public CommonApiResponse sendNotification(SendNotificationRequest sendNotificationRequest) {
        return new CommonApiResponse("notification was sent via Email");
    }

}
