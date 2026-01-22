package tt.patterns.playground.pattern.strategy;

import org.springframework.stereotype.Component;
import tt.patterns.playground.dto.CommonApiResponse;

@Component
public class SmsNotification implements SendNotificationStrategy {

    @Override
    public boolean isApplicableForNotification(SendNotificationRequest sendNotificationRequest) {
        return NotificationType.SMS.equals(sendNotificationRequest.notificationType());
    }

    @Override
    public CommonApiResponse sendNotification(SendNotificationRequest sendNotificationRequest) {
        return new CommonApiResponse("Notification was sent via SMS");
    }

}
