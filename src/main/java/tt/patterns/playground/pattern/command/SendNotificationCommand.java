package tt.patterns.playground.pattern.command;

import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import tt.patterns.playground.pattern.strategy.NotificationType;
import tt.patterns.playground.pattern.strategy.SendNotificationRequest;
import tt.patterns.playground.service.NotificationService;

@Order(2)
@Component
@RequiredArgsConstructor
public class SendNotificationCommand implements PlaceOrderCommand {

    private final NotificationService notificationService;

    @Override
    public void execute() {
        notificationService.sendNotification(
                new SendNotificationRequest(
                        NotificationType.EMAIL,
                        "your order has been placed"
                )
        );
    }

}
