package tt.patterns.playground.pattern.adapter;

// third-party API example
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;

@Slf4j
public class StripeClient {

    public void charge(BigDecimal amount) {
        log.info("Paid via Stripe: {}", amount);
    }

}
