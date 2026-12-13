package tn.esprit.yassinezouari4iot3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.yassinezouari4iot3.Domain.Employe;
import tn.esprit.yassinezouari4iot3.Services.IemployeService;

import java.util.List;

@Tag(name = "employe", description = "Gestion des employes")
@RequiredArgsConstructor
@RestController
@RequestMapping("employe")
public class EmployeRestController
{
    private final IemployeService employeService;

    @Operation(summary = "afficher la liste des employes")
    @GetMapping
    public List<Employe> findAll()
    {
        return employeService.getAllEmployes();
    }

    @Operation(summary = "afficher un employe selon id")
    @GetMapping("/{id}")
    public Employe findById(@PathVariable Long id)
    {
        return employeService.getEmployeById(id);
    }

    @Operation(summary = "ajouter un employe")
    @PostMapping
    public Employe create(@RequestBody Employe employe)
    {
        return employeService.createEmploye(employe);
    }

    @Operation(summary = "modifier un employe")
    @PutMapping
    public Employe update(@RequestBody Employe employe)
    {
        return employeService.updateEmploye(employe);
    }

    @Operation(summary = "supprimer un employe selon id")
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id)
    {
        employeService.deleteEmploye(id);
    }
}
