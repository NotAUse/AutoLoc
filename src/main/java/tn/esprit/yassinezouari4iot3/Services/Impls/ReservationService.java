package tn.esprit.yassinezouari4iot3.Services.Impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.yassinezouari4iot3.Domain.Reservation;
import tn.esprit.yassinezouari4iot3.Repositories.IreservationRepository;
import tn.esprit.yassinezouari4iot3.Services.IreservationService;

import java.util.List;

@AllArgsConstructor
@Service
public class ReservationService implements IreservationService
{
    private IreservationRepository reservationRepository;

    @Override
    public Reservation createReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation getReservationById(Long id) {
        return reservationRepository.findById(id).orElse(null);
    }

    @Override
    public Reservation updateReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public void deleteReservation(Long id) {
        reservationRepository.deleteById(id);
    }

    @Override
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }
}
