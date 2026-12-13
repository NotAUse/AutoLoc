package tn.esprit.yassinezouari4iot3.Services.Impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.yassinezouari4iot3.Domain.Contrat;
import tn.esprit.yassinezouari4iot3.Repositories.IcontratRepository;
import tn.esprit.yassinezouari4iot3.Services.IcontratService;

import java.util.List;

@AllArgsConstructor
@Service
public class ContratService implements IcontratService
{
    private IcontratRepository contratRepository;

    @Override
    public Contrat createContrat(Contrat contrat) {
        return contratRepository.save(contrat);
    }

    @Override
    public Contrat getContratById(Long id) {
        return contratRepository.findById(id).orElse(null);
    }

    @Override
    public Contrat updateContrat(Contrat contrat) {
        return contratRepository.save(contrat);
    }

    @Override
    public void deleteContrat(Long id) {
        contratRepository.deleteById(id);
    }

    @Override
    public List<Contrat> getAllContrats() {
        return contratRepository.findAll();
    }
}
