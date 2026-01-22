package tt.patterns.playground.pattern.observer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import tt.patterns.playground.pattern.strategy.SendNotificationRequest;
import tt.patterns.playground.pattern.strategy.SendNotificationStrategySelector;

@Component
@RequiredArgsConstructor
@Slf4j
public class SendNotificationListener {

    private final SendNotificationStrategySelector sendNotificationStrategySelector;

    @Async
//    @Transactional --> so that async operations rolls back DB changes if it fails
    @EventListener
    public void sendNotification(SendNotificationRequest sendNotificationRequest) {
        sendNotificationStrategySelector.sendNotificationUsingStrategy(sendNotificationRequest);
    }

}
