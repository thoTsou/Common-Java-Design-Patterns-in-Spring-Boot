package tt.patterns.playground.pattern.strategy;

import tt.patterns.playground.dto.CommonApiResponse;

public interface SendNotificationStrategy {

    boolean isApplicableForNotification(SendNotificationRequest sendNotificationRequest);

    CommonApiResponse sendNotification(SendNotificationRequest sendNotificationRequest);

}
