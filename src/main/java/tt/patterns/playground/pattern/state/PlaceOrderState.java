package tt.patterns.playground.pattern.state;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import tt.patterns.playground.service.OrderService;

@org.springframework.core.annotation.Order(1)
@Component
@RequiredArgsConstructor
@Slf4j
public class PlaceOrderState implements OrderState {

    private final OrderService orderService;

    @Override
    public void processOrder(Order order) {
        orderService.placeOrder();
    }

    @Override
    public void rollbackChanges(Order order) {
        log.info("Rollback {} state", getStateName());
    }

    @Override
    public String getStateName() {
        return "Place Order";
    }

    @Override
    public OrderStatus getSuccessStatus() {
        return OrderStatus.ORDER_SENT;
    }

}
