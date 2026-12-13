package tn.esprit.yassinezouari4iot3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.yassinezouari4iot3.Domain.Reservation;

public interface IreservationRepository extends JpaRepository<Reservation,Long> {

}
