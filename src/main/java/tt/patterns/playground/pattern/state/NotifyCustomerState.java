package tt.patterns.playground.pattern.state;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import tt.patterns.playground.pattern.strategy.NotificationType;
import tt.patterns.playground.pattern.strategy.SendNotificationRequest;
import tt.patterns.playground.service.NotificationService;

@org.springframework.core.annotation.Order(2)
@Component
@RequiredArgsConstructor
@Slf4j
public class NotifyCustomerState implements OrderState {

    private final NotificationService notificationService;

    @Override
    public void processOrder(Order order) {
        notificationService.sendNotification(new SendNotificationRequest(
                NotificationType.EMAIL,
                "New order"
                )
        );
    }

    @Override
    public void rollbackChanges(Order order) {
        log.info("Rollback {} state", getStateName());
    }

    @Override
    public String getStateName() {
        return "Notify Customer";
    }

    @Override
    public OrderStatus getSuccessStatus() {
        return OrderStatus.CUSTOMER_NOTIFIED;
    }

}
