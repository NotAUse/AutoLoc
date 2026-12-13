package tn.esprit.yassinezouari4iot3.Services;

import tn.esprit.yassinezouari4iot3.Domain.Reservation;

import java.util.List;

public interface IreservationService
{
    Reservation createReservation(Reservation reservation);
    Reservation getReservationById(Long id);
    Reservation updateReservation(Reservation reservation);
    void deleteReservation(Long id);
    List<Reservation> getAllReservations();
}
