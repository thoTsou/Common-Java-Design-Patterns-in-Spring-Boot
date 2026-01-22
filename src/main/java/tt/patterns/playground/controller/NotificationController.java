package tt.patterns.playground.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tt.patterns.playground.dto.CommonApiResponse;
import tt.patterns.playground.pattern.strategy.SendNotificationRequest;
import tt.patterns.playground.service.NotificationService;

@RestController
@RequestMapping("/notification")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    // example API for Strategy Pattern
    @PostMapping
    public ResponseEntity<CommonApiResponse> sendNotification(
            @RequestBody SendNotificationRequest sendNotificationRequest) {
        CommonApiResponse apiResponse = notificationService.sendNotification(sendNotificationRequest);

        return ResponseEntity.ok(apiResponse);
    }

    // example API for Observer Pattern
    @PostMapping("/async")
    public ResponseEntity<CommonApiResponse> sendNotificationAsync(
            @RequestBody SendNotificationRequest sendNotificationRequest) {
        notificationService.sendNotificationAsync(sendNotificationRequest);

        return ResponseEntity.ok(new CommonApiResponse("notification was been sent async"));
    }

}
