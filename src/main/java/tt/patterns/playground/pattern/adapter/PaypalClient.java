package tt.patterns.playground.pattern.adapter;

import lombok.extern.slf4j.Slf4j;

// third-party API example
@Slf4j
public class PaypalClient {

    public void sendPayment(double value) {
        log.info("Paid via PayPal: {}", value);
    }

}
