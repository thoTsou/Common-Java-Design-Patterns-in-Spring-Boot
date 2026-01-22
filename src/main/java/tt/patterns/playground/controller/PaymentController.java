package tt.patterns.playground.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tt.patterns.playground.dto.CommonApiResponse;
import tt.patterns.playground.pattern.adapter.PaymentRequest;
import tt.patterns.playground.service.PaymentService;

@RestController
@RequestMapping("/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    // example API for Adapter Pattern
    @PostMapping
    public CommonApiResponse makePayment(@RequestBody PaymentRequest paymentRequest) {
        paymentService.makePayment(paymentRequest);

        return new CommonApiResponse("payment has been completed");
    }

}
