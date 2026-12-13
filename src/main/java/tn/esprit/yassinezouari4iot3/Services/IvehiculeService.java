package tn.esprit.yassinezouari4iot3.Services;

import tn.esprit.yassinezouari4iot3.Domain.CategorieVehicule;
import tn.esprit.yassinezouari4iot3.Domain.StatutVehicule;
import tn.esprit.yassinezouari4iot3.Domain.Vehicule;
import tn.esprit.yassinezouari4iot3.Web.DTO.NbVehiculesAgenceDTO;
import tn.esprit.yassinezouari4iot3.Web.DTO.VehiculeRequestDTO;
import tn.esprit.yassinezouari4iot3.Web.DTO.VehiculeResponseDTO;
import tn.esprit.yassinezouari4iot3.Web.DTO.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;

import java.util.List;

public interface IvehiculeService {
    Vehicule createVehicule(Vehicule vehicule);
    Vehicule getVehiculeById(Long id);
    Vehicule updateVehicule(Vehicule vehicule);
    void deleteVehicule(Long id);
    List<Vehicule> getAllVehicules();
    Vehicule affectationvehiculeagence(Long id, Long id2);
    Vehicule affectationvehiculequipement(Long id, Long id2);
    Vehicule desaffectationvehiculeagence(Long id, Long id2);
    Vehicule desaffectationvehiculequipement(Long id, Long id2);
    Vehicule addvehicule_assigntoagence(Vehicule vehicule,Long id);
    Vehicule addvehicule_equipement_assigntoagence(Vehicule vehicule,Long id);
    //VehiculeDto toDTO(Vehicule vehicule);
    VehiculeResponseDTO getVehiculeDtoById(Long id);

    List<Vehicule> getVehiculeByCategorie(CategorieVehicule categorie);

    List<Vehicule> getVehiculesByAgenceVille(String ville);
    List<Vehicule> getVehiculesByAgenceNom(String nomAgence);
    List<Vehicule> getVehiculesByAgenceAndStatut(Long idAgence, StatutVehicule statut);
    long countVehiculesByAgence(Long idAgence);
    List<Vehicule> getVehiculesByCategorieAndAgenceNom(CategorieVehicule categorie, String nomAgence);


    // ===== Atelier 9 : DTO =====
    VehiculeResponseDTO findById(Long id);
    List<VehiculeResumeDTO> findAll();
    VehiculeResponseDTO create(VehiculeRequestDTO dto);

    // ===== Keywords K1 - K10 =====
    List<VehiculeResumeDTO> findByMarque(String marque);
    List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);
    List<VehiculeResumeDTO> findByTarifBetween(BigDecimal min, BigDecimal max);
    List<VehiculeResumeDTO> findByModeleContaining(String motCle);
    List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories);
    boolean existsByImmatriculation(String immatriculation);
    long countByStatut(StatutVehicule statut);
    List<VehiculeResumeDTO> findTop3MoinsChers();
    List<VehiculeResumeDTO> findByAgenceId(Long agenceId);
    List<VehiculeResumeDTO> findSansAgence();

    // ===== Jointures J1 - J8 =====
    List<VehiculeResumeDTO> findByVilleAgence(String ville);
    List<VehiculeResumeDTO> findByEquipement(String libelle);
    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n);
    List<VehiculeResumeDTO> findReservesParClient(Long clientId);
    List<VehiculeResumeDTO> findJamaisReserves();
    List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date);
    List<NbVehiculesAgenceDTO> compterParAgence();
}
