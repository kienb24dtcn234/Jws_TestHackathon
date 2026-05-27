package re.exam.aspect;

import lombok.extern.slf4j. Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* re.exam.service.MedicationService.create(..)) || " +
            "execution(* re.exam.service.MedicationService.update(..)) || " +
            "execution(* re.exam.service.MedicationService.patch(..))")
    public void logBeforeCreateOrUpdate(JoinPoint joinPoint) {
        log.info("Method called: {}, Args: {}", joinPoint.getSignature().getName(), joinPoint.getArgs());
    }
}

