package tn.esprit.yassinezouari4iot3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.yassinezouari4iot3.Domain.Reservation;
import tn.esprit.yassinezouari4iot3.Services.IreservationService;

import java.util.List;

@Tag(name = "reservation", description = "Gestion des reservations")
@RequiredArgsConstructor
@RestController
@RequestMapping("reservation")
public class ReservationRestController
{
    private final IreservationService reservationService;

    @Operation(summary = "afficher la liste des reservations")
    @GetMapping
    public List<Reservation> findAll()
    {
        return reservationService.getAllReservations();
    }

    @Operation(summary = "afficher une reservation selon id")
    @GetMapping("/{id}")
    public Reservation findById(@PathVariable Long id)
    {
        return reservationService.getReservationById(id);
    }

    @Operation(summary = "ajouter une reservation")
    @PostMapping
    public Reservation create(@RequestBody Reservation reservation)
    {
        return reservationService.createReservation(reservation);
    }

    @Operation(summary = "modifier une reservation")
    @PutMapping
    public Reservation update(@RequestBody Reservation reservation)
    {
        return reservationService.updateReservation(reservation);
    }

    @Operation(summary = "supprimer une reservation selon id")
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id)
    {
        reservationService.deleteReservation(id);
    }
}
