package tt.patterns.playground.service;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import tt.patterns.playground.dto.CommonApiResponse;
import tt.patterns.playground.pattern.strategy.SendNotificationRequest;
import tt.patterns.playground.pattern.strategy.SendNotificationStrategySelector;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final ApplicationEventPublisher eventPublisher;
    private final SendNotificationStrategySelector sendNotificationStrategySelector;

    public CommonApiResponse sendNotification(SendNotificationRequest sendNotificationRequest) {
        String responseText = sendNotificationStrategySelector.sendNotificationUsingStrategy(sendNotificationRequest);

        return new CommonApiResponse(responseText);
    }

    public void sendNotificationAsync(SendNotificationRequest sendNotificationRequest) {
        eventPublisher.publishEvent(sendNotificationRequest);
    }

}
