package tn.esprit.yassinezouari4iot3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.yassinezouari4iot3.Domain.Client;
import tn.esprit.yassinezouari4iot3.Services.IclientService;

import java.util.List;

@Tag(name = "client", description = "Gestion des clients")
@RequiredArgsConstructor
@RestController
@RequestMapping("client")
public class ClientRestController
{
    private final IclientService clientService;

    @Operation(summary = "afficher la liste des clients")
    @GetMapping
    public List<Client> findAll()
    {
        return clientService.getAllClients();
    }

    @Operation(summary = "afficher un client selon id")
    @GetMapping("/{id}")
    public Client findById(@PathVariable Long id)
    {
        return clientService.getClientById(id);
    }

    @Operation(summary = "ajouter un client")
    @PostMapping
    public Client create(@RequestBody Client client)
    {
        return clientService.createClient(client);
    }

    @Operation(summary = "modifier un client")
    @PutMapping
    public Client update(@RequestBody Client client)
    {
        return clientService.updateClient(client);
    }

    @Operation(summary = "supprimer un client selon id")
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id)
    {
        clientService.deleteClient(id);
    }
}
