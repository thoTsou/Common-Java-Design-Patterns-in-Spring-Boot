package tt.patterns.playground.pattern.strategy;

public record SendNotificationRequest(
        NotificationType notificationType,
        String messageText
) { }
