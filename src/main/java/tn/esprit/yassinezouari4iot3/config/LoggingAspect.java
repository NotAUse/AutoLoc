package tn.esprit.yassinezouari4iot3.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

// TP 01 - journalisation
@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* tn.esprit.yassinezouari4iot3.Services..*.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        log.info("[BEFORE] Methode : {} | Parametres : {}",
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));
    }

    @After("execution(* tn.esprit.yassinezouari4iot3.Services..*.*(..))")
    public void logAfter(JoinPoint joinPoint) {
        log.info("[AFTER] Fin d'execution de la methode : {}",
                joinPoint.getSignature().getName());
    }
}
