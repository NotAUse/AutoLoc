package tn.esprit.yassinezouari4iot3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.yassinezouari4iot3.Domain.Maintenance;
import tn.esprit.yassinezouari4iot3.Services.ImaintenanceService;

import java.util.List;

@Tag(name = "maintenance", description = "Gestion des maintenances")
@RequiredArgsConstructor
@RestController
@RequestMapping("maintenance")
public class MaintenanceRestController
{
    private final ImaintenanceService maintenanceService;

    @Operation(summary = "afficher la liste des maintenances")
    @GetMapping
    public List<Maintenance> findAll()
    {
        return maintenanceService.getAllMaintenances();
    }

    @Operation(summary = "afficher une maintenance selon id")
    @GetMapping("/{id}")
    public Maintenance findById(@PathVariable Long id)
    {
        return maintenanceService.getMaintenanceById(id);
    }

    @Operation(summary = "ajouter une maintenance")
    @PostMapping
    public Maintenance create(@RequestBody Maintenance maintenance)
    {
        return maintenanceService.createMaintenance(maintenance);
    }

    @Operation(summary = "modifier une maintenance")
    @PutMapping
    public Maintenance update(@RequestBody Maintenance maintenance)
    {
        return maintenanceService.updateMaintenance(maintenance);
    }

    @Operation(summary = "supprimer une maintenance selon id")
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id)
    {
        maintenanceService.deleteMaintenance(id);
    }
}
