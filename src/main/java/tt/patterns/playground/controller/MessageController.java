package tt.patterns.playground.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tt.patterns.playground.dto.CommonApiResponse;
import tt.patterns.playground.pattern.decorator.MessageService;

@RestController
@RequestMapping("/message")
@RequiredArgsConstructor
public class MessageController {

    private final MessageService messageService;

    // example API for Decorator Pattern
    @PostMapping
    public CommonApiResponse sendMessage() {
        String decoratedMessage = messageService.sendMessage("My name is Thodoris");

        return new CommonApiResponse(decoratedMessage);
    }

}
