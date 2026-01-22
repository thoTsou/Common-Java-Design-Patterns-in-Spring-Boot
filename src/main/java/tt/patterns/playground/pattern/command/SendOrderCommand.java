package tt.patterns.playground.pattern.command;

import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import tt.patterns.playground.service.OrderService;

@Order(1)
@Component
@RequiredArgsConstructor
public class SendOrderCommand implements PlaceOrderCommand {

    private final OrderService orderService;

    @Override
    public void execute() {
        orderService.placeOrder();
    }
}
