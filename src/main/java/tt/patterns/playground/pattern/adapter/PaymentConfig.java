package tt.patterns.playground.pattern.adapter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PaymentConfig {

    @Bean
    public PaypalClient paypalClient() {
        return new PaypalClient();
    }

    @Bean
    public StripeClient stripeClient() {
        return new StripeClient();
    }

}
