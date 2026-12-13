package tn.esprit.yassinezouari4iot3.Services.Impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.yassinezouari4iot3.Domain.Client;
import tn.esprit.yassinezouari4iot3.Repositories.IclientRepository;
import tn.esprit.yassinezouari4iot3.Services.IclientService;

import java.util.List;

@AllArgsConstructor
@Service
public class ClientService implements IclientService
{
    private IclientRepository clientRepository;

    @Override
    public Client createClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public Client getClientById(Long id) {
        return clientRepository.findById(id).orElse(null);
    }

    @Override
    public Client updateClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public void deleteClient(Long id) {
        clientRepository.deleteById(id);
    }

    @Override
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }
}
