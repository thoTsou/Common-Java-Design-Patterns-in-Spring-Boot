package tt.patterns.playground.pattern.decorator;

public interface MessageDecorator {

    MessageService decorate(MessageService messageService);

}
