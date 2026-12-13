package tn.esprit.yassinezouari4iot3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.yassinezouari4iot3.Domain.Paiement;

public interface IpaiementRepository extends JpaRepository<Paiement,Long> {
}
