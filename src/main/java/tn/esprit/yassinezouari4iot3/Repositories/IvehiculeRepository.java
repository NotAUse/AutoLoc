package tn.esprit.yassinezouari4iot3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.yassinezouari4iot3.Domain.CategorieVehicule;
import tn.esprit.yassinezouari4iot3.Domain.StatutVehicule;
import tn.esprit.yassinezouari4iot3.Domain.Vehicule;
import tn.esprit.yassinezouari4iot3.Web.DTO.NbVehiculesAgenceDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IvehiculeRepository extends JpaRepository<Vehicule,Long>
{
    // ---- Keywords (derived queries): Spring builds the SQL from the method name ----
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // navigates Vehicule -> agence -> ville
    List<Vehicule> findByAgenceVille(String ville);

    // two keywords combined: And
    List<Vehicule> findByAgenceNomAndStatut(String nom, StatutVehicule statut);

    // keywords: And + Between
    List<Vehicule> findByCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal min, BigDecimal max);

    // keyword: count by statut
    long countByStatut(StatutVehicule statut);

    // ---- JPQL between Vehicule and Agence ----
    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE a.nom = :nomAgence")
    List<Vehicule> getVehiculesByAgenceNom(@Param("nomAgence") String nomAgence);

    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE a.idAgence = :idAgence AND v.statut = :statut")
    List<Vehicule> getVehiculesByAgenceAndStatut(@Param("idAgence") Long idAgence,
                                                 @Param("statut") StatutVehicule statut);

    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE v.categorie = :categorie AND a.nom = :nomAgence")
    List<Vehicule> getVehiculesByCategorieAndAgenceNom(@Param("categorie") CategorieVehicule categorie,
                                                       @Param("nomAgence") String nomAgence);

    @Query("SELECT COUNT(v) FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    long countVehiculesByAgence(@Param("idAgence") Long idAgence);

    // ================= Atelier 9 : Keywords =================

    // K1 - vehicules d'une marque
    List<Vehicule> findByMarque(String marque);

    // K2 - categorie ET statut
    List<Vehicule> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);

    // K3 - tarif entre min et max, tri croissant
    List<Vehicule> findByTarifJournalierBetweenOrderByTarifJournalierAsc(BigDecimal min, BigDecimal max);

    // K4 - modele contenant un mot-cle, sans casse
    List<Vehicule> findByModeleContainingIgnoreCase(String motCle);

    // K5 - liste de categories
    List<Vehicule> findByCategorieIn(List<CategorieVehicule> categories);

    // K6 - immatriculation deja existante ?
    boolean existsByImmatriculation(String immatriculation);

    // K7 - nombre de vehicules par statut : countByStatut (plus haut)

    // K8 - les 3 vehicules les moins chers
    List<Vehicule> findTop3ByOrderByTarifJournalierAsc();

    // K9 - vehicules d'une agence (par son id)
    List<Vehicule> findByAgenceIdAgence(Long agenceId);

    // K10 - vehicules sans agence
    List<Vehicule> findByAgenceIsNull();

    // ================= Atelier 9 : Jointures JPQL =================

    // J1 - vehicules des agences d'une ville
    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE a.ville = :ville")
    List<Vehicule> findByVilleAgence(@Param("ville") String ville);

    // J2 - vehicules possedant un equipement donne
    @Query("SELECT DISTINCT v FROM Vehicule v JOIN v.equipements e WHERE e.libelle = :libelle")
    List<Vehicule> findByEquipement(@Param("libelle") String libelle);

    // J3 - vehicules possedant au moins N equipements
    @Query("""
            SELECT v FROM Vehicule v JOIN v.equipements e
            GROUP BY v
            HAVING COUNT(e) >= :n
            """)
    List<Vehicule> findAvecAuMoinsNEquipements(@Param("n") long n);

    // J4 - vehicules deja reserves par un client
    @Query("SELECT DISTINCT v FROM Vehicule v JOIN v.reservations r JOIN r.client c WHERE c.idClient = :clientId")
    List<Vehicule> findReservesParClient(@Param("clientId") Long clientId);

    // J5 - vehicules jamais reserves
    @Query("SELECT v FROM Vehicule v LEFT JOIN v.reservations r WHERE r IS NULL")
    List<Vehicule> findJamaisReserves();

    // J6 - vehicules en maintenance a une date
    @Query("""
            SELECT DISTINCT v FROM Vehicule v JOIN v.maintenances m
            WHERE m.dateDebut <= :date AND (m.dateFin IS NULL OR m.dateFin >= :date)
            """)
    List<Vehicule> findEnMaintenanceLe(@Param("date") LocalDate date);

    // J7 - un vehicule avec son agence et ses equipements en une seule requete
    @Query("""
            SELECT v FROM Vehicule v
            LEFT JOIN FETCH v.agence
            LEFT JOIN FETCH v.equipements
            WHERE v.idVehicule = :id
            """)
    Optional<Vehicule> findByIdAvecEquipements(@Param("id") Long id);

    // J8 - nombre de vehicules par agence, directement en DTO
    @Query("""
            SELECT new tn.esprit.yassinezouari4iot3.Web.DTO.NbVehiculesAgenceDTO(a.nom, COUNT(v))
            FROM Agence a LEFT JOIN a.vehicules v
            GROUP BY a.idAgence, a.nom
            """)
    List<NbVehiculesAgenceDTO> compterParAgence();
}
