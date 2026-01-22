package tt.patterns.playground.pattern.decorator;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.annotation.AnnotationAwareOrderComparator;

import java.util.List;

@Configuration
public class MessageDecorationChainConfig {

    @Bean
    @Primary
    public MessageService getMessageDecorationChain(MessageServiceImpl messageService, List<MessageDecorator> decorators) {
        decorators.sort(AnnotationAwareOrderComparator.INSTANCE);

        MessageService chain = messageService;

        for (MessageDecorator decorator : decorators) {
            chain = decorator.decorate(chain);
        }

        return chain;
    }

}
