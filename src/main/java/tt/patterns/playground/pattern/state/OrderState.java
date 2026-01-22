package tt.patterns.playground.pattern.state;

public interface OrderState {

    void processOrder(Order order);

    void rollbackChanges(Order order);

    String getStateName();

    OrderStatus getSuccessStatus();

}
