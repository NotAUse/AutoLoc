package tn.esprit.yassinezouari4iot3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.yassinezouari4iot3.Domain.Agence;
import tn.esprit.yassinezouari4iot3.Services.IagenceService;

import java.util.List;

@Tag(name = "agence", description = "Gestion des agences")
@RequiredArgsConstructor
@RestController
@RequestMapping("agence")
public class AgenceRestController
{
    private final IagenceService agenceService;

    @Operation(summary = "afficher la liste des agences")
    @GetMapping
    public List<Agence> findAll()
    {
        return agenceService.getAllAgences();
    }

    @Operation(summary = "afficher une agence selon id")
    @GetMapping("/{id}")
    public Agence findById(@PathVariable Long id)
    {
        return agenceService.getAgenceById(id);
    }

    @Operation(summary = "ajouter une agence")
    @PostMapping
    public Agence create(@RequestBody Agence agence)
    {
        return agenceService.createAgence(agence);
    }

    @Operation(summary = "modifier une agence")
    @PutMapping
    public Agence update(@RequestBody Agence agence)
    {
        return agenceService.updateAgence(agence);
    }

    @Operation(summary = "supprimer une agence selon id")
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id)
    {
        agenceService.deleteAgence(id);
    }
}
