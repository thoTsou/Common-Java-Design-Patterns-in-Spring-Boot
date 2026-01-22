package tt.patterns.playground.pattern.adapter;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component("paypalAdapter")
@RequiredArgsConstructor
public class PaypalAdapter implements PaymentProcessor {

    private final PaypalClient paypalClient;

    // adapter translates your interface → third-party API
    @Override
    public void completePayment(PaymentRequest paymentRequest) {
        paypalClient.sendPayment(paymentRequest.amount().doubleValue());
    }

}
