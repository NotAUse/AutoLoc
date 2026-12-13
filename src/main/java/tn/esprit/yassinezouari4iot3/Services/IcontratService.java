package tn.esprit.yassinezouari4iot3.Services;

import tn.esprit.yassinezouari4iot3.Domain.Contrat;

import java.util.List;

public interface IcontratService
{
    Contrat createContrat(Contrat contrat);
    Contrat getContratById(Long id);
    Contrat updateContrat(Contrat contrat);
    void deleteContrat(Long id);
    List<Contrat> getAllContrats();
}
