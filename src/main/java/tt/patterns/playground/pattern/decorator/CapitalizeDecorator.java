package tt.patterns.playground.pattern.decorator;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Order(1)
@Component
public class CapitalizeDecorator implements MessageDecorator {

    @Override
    public MessageService decorate(MessageService delegate) {
        return message -> {
            message = message.toUpperCase();
            return delegate.sendMessage(message);
        };
    }

}
