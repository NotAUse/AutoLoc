package tn.esprit.yassinezouari4iot3.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import tn.esprit.yassinezouari4iot3.Domain.StatutVehicule;
import tn.esprit.yassinezouari4iot3.Repositories.IvehiculeRepository;

@Slf4j
@Component
@EnableScheduling
@RequiredArgsConstructor
public class VehiculeScheduler {

    private final IvehiculeRepository vehiculeRepository;

    // every day at 08:00
    @Scheduled(cron = "0 0 8 * * *")
    public void rapportQuotidien() {
        log.info("[SCHEDULER] Vehicules DISPONIBLES : {} | LOUES : {} | EN MAINTENANCE : {}",
                vehiculeRepository.countByStatut(StatutVehicule.DISPONIBLE),
                vehiculeRepository.countByStatut(StatutVehicule.LOUE),
                vehiculeRepository.countByStatut(StatutVehicule.MAINTENANCE));
    }

    // every 15 seconds (cron: seconds minutes hours day month weekday)
    @Scheduled(cron = "*/15 * * * * *")
    public void alert() {
        log.info("alert");
    }
}
