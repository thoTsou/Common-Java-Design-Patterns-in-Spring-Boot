package tt.patterns.playground.pattern.adapter;

import java.math.BigDecimal;

public record PaymentRequest(PaymentProcessorType processorType, BigDecimal amount) { }
