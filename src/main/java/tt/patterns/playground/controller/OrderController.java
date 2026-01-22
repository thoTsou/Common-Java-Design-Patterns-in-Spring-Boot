package tt.patterns.playground.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tt.patterns.playground.dto.CommonApiResponse;
import tt.patterns.playground.pattern.facade.PlaceOrderFacade;
import tt.patterns.playground.pattern.state.Order;
import tt.patterns.playground.pattern.state.PlaceOrderFlow;
import tt.patterns.playground.service.OrderService;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final PlaceOrderFacade placeOrderFacade;
    private final OrderService orderService;
    private final PlaceOrderFlow placeOrderFlow;

    // example API for showcasing AOP
    @PostMapping
    public ResponseEntity<CommonApiResponse> placeOrder() {
        CommonApiResponse apiResponse = orderService.placeOrder();

        return ResponseEntity.ok(apiResponse);
    }

    // example API for showcasing Facade pattern
    @PostMapping("/facade")
    public ResponseEntity<CommonApiResponse> orchestrateOrderPlacement() {
        CommonApiResponse apiResponse = placeOrderFacade.orchestrateOrderPlacement();

        return ResponseEntity.ok(apiResponse);
    }

    // example API for showcasing Command && Facade patterns combo
    @PostMapping("/facade/command")
    public ResponseEntity<CommonApiResponse> orchestrateOrderCommandPattern() {
        CommonApiResponse apiResponse = placeOrderFacade.orchestrateOrderPlacementCommandPattern();

        return ResponseEntity.ok(apiResponse);
    }

    // example API for showcasing State pattern
    @PostMapping("/state")
    public ResponseEntity<CommonApiResponse> orchestrateOrderStatePattern() {
        placeOrderFlow.run(new Order());

        return ResponseEntity.ok(new CommonApiResponse("order placed"));
    }

}
