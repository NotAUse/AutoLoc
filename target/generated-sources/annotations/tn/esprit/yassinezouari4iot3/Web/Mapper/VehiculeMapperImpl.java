package tn.esprit.yassinezouari4iot3.Web.Mapper;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import tn.esprit.yassinezouari4iot3.Domain.Agence;
import tn.esprit.yassinezouari4iot3.Domain.CategorieVehicule;
import tn.esprit.yassinezouari4iot3.Domain.Equipement;
import tn.esprit.yassinezouari4iot3.Domain.StatutVehicule;
import tn.esprit.yassinezouari4iot3.Domain.Vehicule;
import tn.esprit.yassinezouari4iot3.Web.DTO.VehiculeRequestDTO;
import tn.esprit.yassinezouari4iot3.Web.DTO.VehiculeResponseDTO;
import tn.esprit.yassinezouari4iot3.Web.DTO.VehiculeResumeDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-13T12:10:07+1300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 17.0.21.1 (Oracle Corporation)"
)
@Component
public class VehiculeMapperImpl implements VehiculeMapper {

    @Override
    public VehiculeResponseDTO toDto(Vehicule vehicule) {
        if ( vehicule == null ) {
            return null;
        }

        Long id = null;
        String agenceNom = null;
        List<String> equipements = null;
        String immatriculation = null;
        String marque = null;
        String modele = null;
        CategorieVehicule categorie = null;
        BigDecimal tarifJournalier = null;
        StatutVehicule statut = null;

        id = vehicule.getIdVehicule();
        agenceNom = vehiculeAgenceNom( vehicule );
        equipements = equipementListToStringList( vehicule.getEquipements() );
        immatriculation = vehicule.getImmatriculation();
        marque = vehicule.getMarque();
        modele = vehicule.getModele();
        categorie = vehicule.getCategorie();
        tarifJournalier = vehicule.getTarifJournalier();
        statut = vehicule.getStatut();

        VehiculeResponseDTO vehiculeResponseDTO = new VehiculeResponseDTO( id, immatriculation, marque, modele, categorie, tarifJournalier, statut, agenceNom, equipements );

        return vehiculeResponseDTO;
    }

    @Override
    public VehiculeResumeDTO toResumeDto(Vehicule vehicule) {
        if ( vehicule == null ) {
            return null;
        }

        Long id = null;
        String immatriculation = null;
        String marque = null;
        String modele = null;

        id = vehicule.getIdVehicule();
        immatriculation = vehicule.getImmatriculation();
        marque = vehicule.getMarque();
        modele = vehicule.getModele();

        VehiculeResumeDTO vehiculeResumeDTO = new VehiculeResumeDTO( id, immatriculation, marque, modele );

        return vehiculeResumeDTO;
    }

    @Override
    public List<VehiculeResumeDTO> toResumeDtoList(List<Vehicule> vehicules) {
        if ( vehicules == null ) {
            return null;
        }

        List<VehiculeResumeDTO> list = new ArrayList<VehiculeResumeDTO>( vehicules.size() );
        for ( Vehicule vehicule : vehicules ) {
            list.add( toResumeDto( vehicule ) );
        }

        return list;
    }

    @Override
    public Vehicule toEntity(VehiculeRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Vehicule vehicule = new Vehicule();

        vehicule.setImmatriculation( dto.immatriculation() );
        vehicule.setMarque( dto.marque() );
        vehicule.setModele( dto.modele() );
        vehicule.setCategorie( dto.categorie() );
        vehicule.setTarifJournalier( dto.tarifJournalier() );

        vehicule.setStatut( StatutVehicule.DISPONIBLE );

        return vehicule;
    }

    private String vehiculeAgenceNom(Vehicule vehicule) {
        Agence agence = vehicule.getAgence();
        if ( agence == null ) {
            return null;
        }
        return agence.getNom();
    }

    protected List<String> equipementListToStringList(List<Equipement> list) {
        if ( list == null ) {
            return null;
        }

        List<String> list1 = new ArrayList<String>( list.size() );
        for ( Equipement equipement : list ) {
            list1.add( toLibelle( equipement ) );
        }

        return list1;
    }
}
