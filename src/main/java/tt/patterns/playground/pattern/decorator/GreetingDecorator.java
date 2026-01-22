package tt.patterns.playground.pattern.decorator;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Order(2)
@Component
public class GreetingDecorator implements MessageDecorator {

    @Override
    public MessageService decorate(MessageService delegate) {
        return message -> {
            message = "Hello. " + message;
            return delegate.sendMessage(message);
        };
    }

}
