package org.example.transfer.aspect;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class RequestLoggingAspect {

    private final Logger log = LoggerFactory.getLogger(this.getClass());
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Pointcut("within(org.example.transfer.controller..*)")
    public void controllerLayer() {
    }

    @Before("controllerLayer()")
    public void logBefore(JoinPoint joinPoint) {
        try {
            Object[] args = joinPoint.getArgs();
            if (args.length > 0) {
                log.info("### DB1_REQUEST: Method: {} | Payload: {} ###",
                        joinPoint.getSignature().toShortString(),
                        objectMapper.writeValueAsString(args[0]));
            }
        } catch (Exception e) {
            log.warn("So'rovni JSON formatda loglashda xatolik: {}", e.getMessage());
        }
    }
}