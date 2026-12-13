package tn.esprit.yassinezouari4iot3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.yassinezouari4iot3.Domain.Equipement;
import tn.esprit.yassinezouari4iot3.Services.IequipementService;

import java.util.List;

@Tag(name = "equipement", description = "Gestion des equipements")
@RequiredArgsConstructor
@RestController
@RequestMapping("equipement")
public class EquipementRestController
{
    private final IequipementService equipementService;

    @Operation(summary = "afficher la liste des equipements")
    @GetMapping
    public List<Equipement> findAll()
    {
        return equipementService.getAllEquipements();
    }

    @Operation(summary = "afficher un equipement selon id")
    @GetMapping("/{id}")
    public Equipement findById(@PathVariable Long id)
    {
        return equipementService.getEquipementById(id);
    }

    @Operation(summary = "ajouter un equipement")
    @PostMapping
    public Equipement create(@RequestBody Equipement equipement)
    {
        return equipementService.createEquipement(equipement);
    }

    @Operation(summary = "modifier un equipement")
    @PutMapping
    public Equipement update(@RequestBody Equipement equipement)
    {
        return equipementService.updateEquipement(equipement);
    }

    @Operation(summary = "supprimer un equipement selon id")
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id)
    {
        equipementService.deleteEquipement(id);
    }
}
