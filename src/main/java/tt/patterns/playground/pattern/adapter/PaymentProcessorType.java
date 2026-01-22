package tt.patterns.playground.pattern.adapter;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public enum PaymentProcessorType {

    STRIPE("stripeAdapter"),

    PAYPAL("paypalAdapter");

    private final String paymentAdapterBeanName;

}
