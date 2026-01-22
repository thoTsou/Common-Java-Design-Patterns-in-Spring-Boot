package tt.patterns.playground.service;

import org.springframework.stereotype.Service;
import tt.patterns.playground.dto.CommonApiResponse;

@Service
public class OrderService {
    
    public CommonApiResponse placeOrder() {
        return new CommonApiResponse("order has been placed");
    }
    
}
