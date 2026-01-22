package tt.patterns.playground.pattern.state;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.AnnotationAwareOrderComparator;
import org.springframework.stereotype.Component;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class PlaceOrderFlow {

    private final List<OrderState> orderStates;

    public void run(Order order) {
        AnnotationAwareOrderComparator.sort(orderStates);
        Deque<OrderState> executedStates = new ArrayDeque<>();

        try {
            for (OrderState state : orderStates) {
                log.info("Executing state: {}", state.getStateName());
                state.processOrder(order);
                executedStates.push(state);
                log.info("Order State: {}", state.getSuccessStatus());
            }
        } catch (Exception ex) {
            log.error("State failed: {}", ex.getMessage());
            rollback(order, executedStates);
            throw ex;
        }
    }

    private void rollback(Order order, Deque<OrderState> executedStates) {
        log.warn("Rollback started");

        while (!executedStates.isEmpty()) {
            OrderState state = executedStates.pop();
            try {
                log.warn("Rollback state: {}", state.getStateName());
                state.rollbackChanges(order);
            } catch (Exception e) {
                log.error("Rollback failed for {}", state.getStateName(), e);
            }
        }
    }

}
