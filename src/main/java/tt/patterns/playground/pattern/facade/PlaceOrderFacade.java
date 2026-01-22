package tt.patterns.playground.pattern.facade;

import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.AnnotationAwareOrderComparator;
import org.springframework.stereotype.Component;
import tt.patterns.playground.dto.CommonApiResponse;
import tt.patterns.playground.pattern.command.PlaceOrderCommand;
import tt.patterns.playground.pattern.strategy.NotificationType;
import tt.patterns.playground.pattern.strategy.SendNotificationRequest;
import tt.patterns.playground.service.NotificationService;
import tt.patterns.playground.service.OrderService;

import java.util.List;

@Component
@RequiredArgsConstructor
public class PlaceOrderFacade {

    private final OrderService orderService;
    private final NotificationService notificationService;

    private final List<PlaceOrderCommand> placeOrderCommands;

//    @Transactional
    public CommonApiResponse orchestrateOrderPlacement() {
        orderService.placeOrder();
        notificationService.sendNotification(
                new SendNotificationRequest(
                        NotificationType.EMAIL,
                        "your order has been placed"
                )
        );

        return new CommonApiResponse("order placement orchestration has been completed with success");
    }

    //    @Transactional
    public CommonApiResponse orchestrateOrderPlacementCommandPattern() {
        AnnotationAwareOrderComparator.sort(placeOrderCommands);

        for (PlaceOrderCommand placeOrderCommand : placeOrderCommands) {
            placeOrderCommand.execute();
        }

        return new CommonApiResponse("order placement orchestration has been completed with command pattern utilization");
    }

}
