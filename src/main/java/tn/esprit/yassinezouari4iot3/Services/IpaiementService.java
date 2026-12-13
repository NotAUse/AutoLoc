package tn.esprit.yassinezouari4iot3.Services;

import tn.esprit.yassinezouari4iot3.Domain.Paiement;

import java.util.List;

public interface IpaiementService
{
    Paiement createPaiement(Paiement paiement);
    Paiement getPaiementById(Long id);
    Paiement updatePaiement(Paiement paiement);
    void deletePaiement(Long id);
    List<Paiement> getAllPaiements();
}
