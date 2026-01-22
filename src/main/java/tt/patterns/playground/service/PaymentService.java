package tt.patterns.playground.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tt.patterns.playground.pattern.adapter.PaymentProcessor;
import tt.patterns.playground.pattern.adapter.PaymentProcessorFactory;
import tt.patterns.playground.pattern.adapter.PaymentRequest;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentProcessorFactory paymentProcessorFactory;

    public void makePayment(PaymentRequest paymentRequest) {
        PaymentProcessor paymentProcessor = paymentProcessorFactory.getProcessor(paymentRequest.processorType());

        paymentProcessor.completePayment(paymentRequest);
    }

}
