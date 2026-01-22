package tt.patterns.playground.pattern.decorator;

import org.springframework.stereotype.Service;

@Service
public class MessageServiceImpl implements MessageService {

    @Override
    public String sendMessage(String message) {
        return message;
    }

}
