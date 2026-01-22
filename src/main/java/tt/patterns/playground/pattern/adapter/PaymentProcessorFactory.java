package tt.patterns.playground.pattern.adapter;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class PaymentProcessorFactory {

    private final Map<String, PaymentProcessor> paymentProcessorMap;

    public PaymentProcessor getProcessor(PaymentProcessorType processorType) {
        return paymentProcessorMap.get(processorType.getPaymentAdapterBeanName());
    }

}
