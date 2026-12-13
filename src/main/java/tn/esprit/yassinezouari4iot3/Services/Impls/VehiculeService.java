package tn.esprit.yassinezouari4iot3.Services.Impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.yassinezouari4iot3.Domain.Agence;
import tn.esprit.yassinezouari4iot3.Domain.CategorieVehicule;
import tn.esprit.yassinezouari4iot3.Domain.Equipement;
import tn.esprit.yassinezouari4iot3.Domain.StatutVehicule;
import tn.esprit.yassinezouari4iot3.Domain.Vehicule;
import tn.esprit.yassinezouari4iot3.Repositories.IagenceRepository;
import tn.esprit.yassinezouari4iot3.Repositories.IequipementRepository;
import tn.esprit.yassinezouari4iot3.Repositories.IvehiculeRepository;
import tn.esprit.yassinezouari4iot3.Services.IvehiculeService;
import tn.esprit.yassinezouari4iot3.Web.DTO.NbVehiculesAgenceDTO;
import tn.esprit.yassinezouari4iot3.Web.DTO.VehiculeRequestDTO;
import tn.esprit.yassinezouari4iot3.Web.DTO.VehiculeResponseDTO;
import tn.esprit.yassinezouari4iot3.Web.DTO.VehiculeResumeDTO;
import tn.esprit.yassinezouari4iot3.Web.Exception.BusinessException;
import tn.esprit.yassinezouari4iot3.Web.Exception.ResourceNotFoundException;
import tn.esprit.yassinezouari4iot3.Web.Mapper.VehiculeMapper;

import java.math.BigDecimal;
import java.time.LocalDate;

import java.util.List;

@AllArgsConstructor
@Service
public class VehiculeService implements IvehiculeService {

    private IvehiculeRepository vehiculeRepository;
    private IagenceRepository agenceRepository;
    private IequipementRepository equipementRepository;
    private VehiculeMapper vehiculeMapper;

    @Override
    public Vehicule createVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule getVehiculeById(Long id) {
        return vehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public Vehicule updateVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    public List<Vehicule> getAllVehicules() {
        return vehiculeRepository.findAll();
    }

    // ---------- helpers ----------

    private Vehicule findVehicule(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule introuvable : " + id));
    }

    private Agence findAgence(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence introuvable : " + id));
    }

    private Equipement findEquipement(Long id) {
        return equipementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement introuvable : " + id));
    }

    // ---------- affectations ----------

    @Override
    @Transactional
    public Vehicule affectationvehiculeagence(Long id, Long id2) {
        Vehicule vehicule = findVehicule(id);
        Agence agence = findAgence(id2);
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule affectationvehiculequipement(Long id, Long id2) {
        Vehicule vehicule = findVehicule(id);
        Equipement equipement = findEquipement(id2);
        if (!vehicule.getEquipements().contains(equipement)) {
            vehicule.getEquipements().add(equipement);
        }
        return vehiculeRepository.save(vehicule);
    }

    // ---------- desaffectations ----------

    @Override
    @Transactional
    public Vehicule desaffectationvehiculeagence(Long id, Long id2) {
        Vehicule vehicule = findVehicule(id);
        Agence agence = findAgence(id2);
        // only remove it if the vehicule is really linked to THIS agence
        if (agence.equals(vehicule.getAgence())) {
            vehicule.setAgence(null);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule desaffectationvehiculequipement(Long id, Long id2) {
        Vehicule vehicule = findVehicule(id);
        Equipement equipement = findEquipement(id2);
        vehicule.getEquipements().remove(equipement);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule addvehicule_assigntoagence(Vehicule vehicule, Long id) {
        Agence agence = findAgence(id);
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule addvehicule_equipement_assigntoagence(Vehicule vehicule, Long id) {
        Agence agence = findAgence(id);
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    /*@Override
    public VehiculeDto toDTO(Vehicule vehicule) {
        VehiculeDto vehiculeDto = new VehiculeDto();
        vehiculeDto.setImmatriculation(vehicule.getImmatriculation());
        vehiculeDto.setMarque(vehicule.getMarque());
        vehiculeDto.setModele(vehicule.getModele());
        vehiculeDto.setCategorie(vehicule.getCategorie());
        vehiculeDto.setTarifJournalier(vehicule.getTarifJournalier());
        vehiculeDto.setNom(vehicule.getAgence().getNom());
        return vehiculeDto;
    }*/

    @Override
    public VehiculeResponseDTO getVehiculeDtoById(Long id) {
        Vehicule vehicule = findVehicule(id);
        return vehiculeMapper.toDto(vehicule);      // ← lowercase: the injected object
    }

    @Override
    public  List<Vehicule> getVehiculeByCategorie(CategorieVehicule categorie) {
        return  vehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> getVehiculesByAgenceVille(String ville) {
        return vehiculeRepository.findByAgenceVille(ville);
    }

    @Override
    public List<Vehicule> getVehiculesByAgenceNom(String nomAgence) {
        return vehiculeRepository.getVehiculesByAgenceNom(nomAgence);
    }

    @Override
    public List<Vehicule> getVehiculesByAgenceAndStatut(Long idAgence, StatutVehicule statut) {
        return vehiculeRepository.getVehiculesByAgenceAndStatut(idAgence, statut);
    }

    @Override
    public List<Vehicule> getVehiculesByCategorieAndAgenceNom(CategorieVehicule categorie, String nomAgence) {
        return vehiculeRepository.getVehiculesByCategorieAndAgenceNom(categorie, nomAgence);
    }

    @Override
    public long countVehiculesByAgence(Long idAgence) {
        return vehiculeRepository.countVehiculesByAgence(idAgence);
    }


    @Override
    @Transactional(readOnly = true)
    public VehiculeResponseDTO findById(Long id) {
        Vehicule vehicule = vehiculeRepository.findByIdAvecEquipements(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule introuvable : " + id));
        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findAll() {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findAll());
    }

    @Override
    @Transactional
    public VehiculeResponseDTO create(VehiculeRequestDTO dto) {
        if (vehiculeRepository.existsByImmatriculation(dto.immatriculation())) {
            throw new BusinessException("Immatriculation deja utilisee : " + dto.immatriculation());
        }
        Vehicule vehicule = vehiculeMapper.toEntity(dto);
        Agence agence = findAgence(dto.agenceId());
        agence.addVehicule(vehicule);
        return vehiculeMapper.toDto(vehiculeRepository.save(vehicule));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByMarque(String marque) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByMarque(marque));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByCategorieAndStatut(categorie, statut));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByTarifBetween(BigDecimal min, BigDecimal max) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByTarifJournalierBetweenOrderByTarifJournalierAsc(min, max));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByModeleContaining(String motCle) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByModeleContainingIgnoreCase(motCle));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByCategorieIn(categories));
    }

    @Override
    public boolean existsByImmatriculation(String immatriculation) {
        return vehiculeRepository.existsByImmatriculation(immatriculation);
    }

    @Override
    public long countByStatut(StatutVehicule statut) {
        return vehiculeRepository.countByStatut(statut);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findTop3MoinsChers() {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findTop3ByOrderByTarifJournalierAsc());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByAgenceId(Long agenceId) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByAgenceIdAgence(agenceId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findSansAgence() {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByAgenceIsNull());
    }

    // ===== Jointures J1 - J8 =====

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByVilleAgence(String ville) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByVilleAgence(ville));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByEquipement(String libelle) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByEquipement(libelle));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findAvecAuMoinsNEquipements(n));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findReservesParClient(Long clientId) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findReservesParClient(clientId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findJamaisReserves() {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findJamaisReserves());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findEnMaintenanceLe(date));
    }

    @Override
    @Transactional(readOnly = true)
    public List<NbVehiculesAgenceDTO> compterParAgence() {
        return vehiculeRepository.compterParAgence();
    }
}
