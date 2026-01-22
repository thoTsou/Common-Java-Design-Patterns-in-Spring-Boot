package tt.patterns.playground.pattern.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import tt.patterns.playground.dto.CommonApiResponse;

@Aspect
@Component
@Slf4j
public class OrderAspect {

    //@Before → only before method execution
    //
    //@After → only after (even if exception occurs)
    //
    //@AfterReturning → after successful return
    //
    //@AfterThrowing → after exception
    //
    //@Around → wraps the method, can control execution (Proxy pattern)

    // AOP could be used for

    //Logging method calls
    //Lazy-loading resource	--> Heavy object created only when used
    //Security --> Check roles before executing sensitive actions
    //Retry / Resilience
    //Caching --> Add in-memory caching around expensive method
    //Remote RPC / microservices

    // method adds logging and retry logic to service execution
    @Around("execution(public * tt.patterns.playground.service.OrderService.placeOrder())")
    public Object placeOrder(ProceedingJoinPoint joinPoint) throws Throwable {
        int attempts = 0;

        while(attempts < 3) {
            try {
                String methodName = joinPoint.getSignature().getName();
                log.info("before calling {}", methodName);

                CommonApiResponse apiResponse = (CommonApiResponse) joinPoint.proceed();
                log.info("after {} has finished its execution", methodName);

                return apiResponse;
            }
            catch(Exception e) {
                attempts++;
            }
        }

        return new CommonApiResponse("order placement failed");
    }

}
