package tn.esprit.yassinezouari4iot3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.yassinezouari4iot3.Domain.Paiement;
import tn.esprit.yassinezouari4iot3.Services.IpaiementService;

import java.util.List;

@Tag(name = "paiement", description = "Gestion des paiements")
@RequiredArgsConstructor
@RestController
@RequestMapping("paiement")
public class PaiementRestController
{
    private final IpaiementService paiementService;

    @Operation(summary = "afficher la liste des paiements")
    @GetMapping
    public List<Paiement> findAll()
    {
        return paiementService.getAllPaiements();
    }

    @Operation(summary = "afficher un paiement selon id")
    @GetMapping("/{id}")
    public Paiement findById(@PathVariable Long id)
    {
        return paiementService.getPaiementById(id);
    }

    @Operation(summary = "ajouter un paiement")
    @PostMapping
    public Paiement create(@RequestBody Paiement paiement)
    {
        return paiementService.createPaiement(paiement);
    }

    @Operation(summary = "modifier un paiement")
    @PutMapping
    public Paiement update(@RequestBody Paiement paiement)
    {
        return paiementService.updatePaiement(paiement);
    }

    @Operation(summary = "supprimer un paiement selon id")
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id)
    {
        paiementService.deletePaiement(id);
    }
}
