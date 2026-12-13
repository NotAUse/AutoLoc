package tn.esprit.yassinezouari4iot3.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

// TP 02 - mesure de performance
@Slf4j
@Aspect
@Component
public class PerformanceAspect {

    private static final long SEUIL_MS = 1000;

    @Around("execution(* tn.esprit.yassinezouari4iot3.Services..*.*(..))")
    public Object mesurerTemps(ProceedingJoinPoint pjp) throws Throwable {
        long debut = System.currentTimeMillis();
        Object resultat = pjp.proceed();
        long duree = System.currentTimeMillis() - debut;

        log.info("[PERF] {} execute en {} ms", pjp.getSignature().getName(), duree);
        if (duree > SEUIL_MS) {
            log.warn("[PERF] methode LENTE : {} ({} ms > {} ms)",
                    pjp.getSignature().getName(), duree, SEUIL_MS);
        }
        return resultat;
    }
}
