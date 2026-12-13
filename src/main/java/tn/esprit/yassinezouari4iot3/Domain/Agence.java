package tn.esprit.yassinezouari4iot3.Domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(exclude = {"employes", "vehicules"})
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
public class Agence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idAgence;
    String nom;
    String ville;
    String adresse;
    String telephone;

    @JsonIgnoreProperties("agence")
    @OneToMany(mappedBy = "agence")
    List<Employe> employes = new ArrayList<>();

    @OneToMany(mappedBy = "agence")
    List<Vehicule> vehicules = new ArrayList<>();

    // synchronisation des deux cotes de l'association
    public void addVehicule(Vehicule vehicule) {
        vehicules.add(vehicule);
        vehicule.setAgence(this);
    }
}
