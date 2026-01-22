package tt.patterns.playground.pattern.adapter;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component("stripeAdapter")
@RequiredArgsConstructor
public class StripeAdapter implements PaymentProcessor {

    private final StripeClient stripeClient;

    // adapter translates your interface → third-party API
    @Override
    public void completePayment(PaymentRequest paymentRequest) {
        stripeClient.charge(paymentRequest.amount());
    }

}
