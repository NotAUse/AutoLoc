package tn.esprit.yassinezouari4iot3.Web.Controller;

import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.yassinezouari4iot3.Domain.CategorieVehicule;
import tn.esprit.yassinezouari4iot3.Domain.StatutVehicule;
import tn.esprit.yassinezouari4iot3.Domain.Vehicule;
import tn.esprit.yassinezouari4iot3.Services.IvehiculeService;
import tn.esprit.yassinezouari4iot3.Web.DTO.VehiculeResponseDTO;

import java.util.List;

@Tag(name = "vehicule", description = "Gestion vehicule")
@RequiredArgsConstructor
@RestController
@RequestMapping("/vehicule")
public class VehiculeRestController {

    private final IvehiculeService vehiculeService;

    @Operation(summary = "ajouter un vehicule")
    @PostMapping
    public Vehicule createVehicule(@Valid @RequestBody Vehicule vehicule) {
        return vehiculeService.createVehicule(vehicule);
    }

    @Operation(summary = "afficher un vehicule selon id")
    @GetMapping("/{id}")
    public Vehicule getVehiculeById(@PathVariable Long id) {
        return vehiculeService.getVehiculeById(id);
    }

    @Operation(summary = "modifier un vehicule")
    @PutMapping
    public Vehicule updateVehicule(@Valid @RequestBody Vehicule vehicule) {
        return vehiculeService.updateVehicule(vehicule);
    }

    @Operation(summary = "supprimer un vehicule")
    @DeleteMapping("/{id}")
    public void deleteVehicule(@PathVariable Long id) {
        vehiculeService.deleteVehicule(id);
    }

    @Operation(summary = "afficher la liste des vehicules")
    @GetMapping
    public List<Vehicule> getAllVehicules() {
        return vehiculeService.getAllVehicules();
    }

    @Operation(summary = "affecter une agence a un vehicule")
    @PutMapping("/{id}/assign/agence/{id2}")
    public Vehicule affectationvehiculeagence(@PathVariable Long id, @PathVariable Long id2) {
        return vehiculeService.affectationvehiculeagence(id, id2);
    }

    @Operation(summary = "affecter un equipement a un vehicule")
    @PutMapping("/{id}/assign/equipement/{id2}")
    public Vehicule affectationvehiculequipement(@PathVariable Long id, @PathVariable Long id2) {
        return vehiculeService.affectationvehiculequipement(id, id2);
    }

    @Operation(summary = "desaffecter une agence a un vehicule")
    @PutMapping("/{id}/unassign/agence/{id2}")
    public Vehicule desaffectationvehiculeagence(@PathVariable Long id, @PathVariable Long id2) {
        return vehiculeService.desaffectationvehiculeagence(id, id2);
    }

    @Operation(summary = "desaffecter un equipement a un vehicule")
    @PutMapping("/{id}/unassign/equipement/{id2}")
    public Vehicule desaffectationvehiculequipement(@PathVariable Long id, @PathVariable Long id2) {
        return vehiculeService.desaffectationvehiculequipement(id, id2);
    }

    @Operation(summary = "ajouter un vehicule et affecter une agence a cet vehicule")
    @PostMapping("/addvehicule_and_assign/{id}")
    public Vehicule addvehicule_assigntoagence(@Valid @RequestBody Vehicule vehicule, @PathVariable Long id)
    {
        return vehiculeService.addvehicule_assigntoagence(vehicule,id);
    }

    @Operation(summary = "ajouter un vehicule et les equipement et affecter une agence a cet vehicule")
    @PostMapping("/addvehicule_equipement_and_assign/{id}")
    public Vehicule addvehicule_equipement_assigntoagence(@Valid @RequestBody Vehicule vehicule, @PathVariable Long id)
    {
        return vehiculeService.addvehicule_equipement_assigntoagence(vehicule,id);
    }

    @Operation(summary = "afficher un vehiculeDTO sel id")
    @GetMapping("/dto/{id}")
    public VehiculeResponseDTO getVehiculeDtoById(@PathVariable Long id) {
        return vehiculeService.getVehiculeDtoById(id);
    }

    @GetMapping("/categorie/{categorie}")
    public  List<Vehicule> getVehiculeByCategorie(@PathVariable CategorieVehicule categorie){
        return vehiculeService.getVehiculeByCategorie(categorie);
    }

    @Operation(summary = "vehicules d'une ville (keyword)")
    @GetMapping("/agence/ville/{ville}")
    public List<Vehicule> getVehiculesByAgenceVille(@PathVariable String ville) {
        return vehiculeService.getVehiculesByAgenceVille(ville);
    }

    @Operation(summary = "vehicules d'une agence par nom (JPQL)")
    @GetMapping("/agence/nom/{nom}")
    public List<Vehicule> getVehiculesByAgenceNom(@PathVariable String nom) {
        return vehiculeService.getVehiculesByAgenceNom(nom);
    }

    @Operation(summary = "vehicules d'une agence selon statut (JPQL)")
    @GetMapping("/agence/{idAgence}/statut/{statut}")
    public List<Vehicule> getVehiculesByAgenceAndStatut(@PathVariable Long idAgence, @PathVariable StatutVehicule statut) {
        return vehiculeService.getVehiculesByAgenceAndStatut(idAgence, statut);
    }

    @Operation(summary = "vehicules d'une categorie appartenant a une agence donnee (JPQL)")
    @GetMapping("/categorie/{categorie}/agence/{nom}")
    public List<Vehicule> getVehiculesByCategorieAndAgenceNom(@PathVariable CategorieVehicule categorie, @PathVariable String nom) {
        return vehiculeService.getVehiculesByCategorieAndAgenceNom(categorie, nom);
    }

    @Operation(summary = "nombre de vehicules d'une agence (JPQL)")
    @GetMapping("/agence/{idAgence}/count")
    public long countVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.countVehiculesByAgence(idAgence);
    }

}
