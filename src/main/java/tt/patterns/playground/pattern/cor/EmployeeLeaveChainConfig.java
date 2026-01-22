package tt.patterns.playground.pattern.cor;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@RequiredArgsConstructor
public class EmployeeLeaveChainConfig {

    private final ManagerHandler managerHandler;
    private final TeamLeadHandler teamLeadHandler;

    @Bean
    @Primary
    public EmployeeLeaveHandler leaveHandlerChain() {
        teamLeadHandler.setNextHandler(managerHandler);
        return teamLeadHandler;
    }

}
