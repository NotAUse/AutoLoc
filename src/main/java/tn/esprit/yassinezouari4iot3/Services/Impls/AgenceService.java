package tn.esprit.yassinezouari4iot3.Services.Impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.yassinezouari4iot3.Domain.Agence;
import tn.esprit.yassinezouari4iot3.Repositories.IagenceRepository;
import tn.esprit.yassinezouari4iot3.Services.IagenceService;

import java.util.List;

@AllArgsConstructor
@Service
public class AgenceService implements IagenceService
{
    private IagenceRepository agenceRepository;

    @Override
    public Agence createAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence getAgenceById(Long id) {
        return agenceRepository.findById(id).orElse(null);
    }

    @Override
    public Agence updateAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public void deleteAgence(Long id) {
        agenceRepository.deleteById(id);
    }

    @Override
    public List<Agence> getAllAgences() {
        return agenceRepository.findAll();
    }
}
