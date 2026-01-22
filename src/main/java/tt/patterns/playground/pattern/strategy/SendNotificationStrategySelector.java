package tt.patterns.playground.pattern.strategy;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class SendNotificationStrategySelector {

    private final List<SendNotificationStrategy> sendNotificationStrategies;

    // proper send notification strategy is selected and applied
    public String sendNotificationUsingStrategy(SendNotificationRequest sendNotificationRequest) {
        return sendNotificationStrategies.stream()
                .filter(notificationStrategy -> notificationStrategy.isApplicableForNotification(sendNotificationRequest))
                .map(notificationStrategy -> notificationStrategy.sendNotification(sendNotificationRequest))
                .findFirst()
                .map(apiResponse -> {
                    log.info("notification has been sent");
                    return apiResponse.responseText();
                })
                .orElse("Notification was not sent. Check provided type");
    }

}
