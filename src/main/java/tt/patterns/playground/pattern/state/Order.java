package tt.patterns.playground.pattern.state;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Order {

    private final OrderStatus orderStatus;
    private final boolean orderSent;
    private final boolean customerNotified;

    public Order() {
        this.orderStatus = OrderStatus.NEW;
        this.orderSent = false;
        this.customerNotified = false;
    }

}
