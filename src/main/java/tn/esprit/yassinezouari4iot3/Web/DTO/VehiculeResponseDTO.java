package tn.esprit.yassinezouari4iot3.Web.DTO;

import tn.esprit.yassinezouari4iot3.Domain.CategorieVehicule;
import tn.esprit.yassinezouari4iot3.Domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public record VehiculeResponseDTO(
        Long id,
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut,
        String agenceNom,
        List<String> equipements
) { }
