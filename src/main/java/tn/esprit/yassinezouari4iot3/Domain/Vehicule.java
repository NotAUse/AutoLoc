package tn.esprit.yassinezouari4iot3.Domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(exclude = {"agence", "maintenances", "equipements", "reservations"})
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
public class Vehicule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idVehicule;
    @NotBlank(message = "immatriculation obligatoire")
    String immatriculation;
    @NotBlank(message = "marque obligatoire")
    String marque;
    @NotBlank(message = "modele obligatoire")
    String modele;

    @NotNull(message = "categorie obligatoire")
    @Enumerated(EnumType.STRING)
    CategorieVehicule categorie;
    @NotNull(message = "tarifJournalier obligatoire")
    @Positive(message = "tarifJournalier doit etre positif")
    BigDecimal tarifJournalier;

    @Enumerated(EnumType.STRING)
    StatutVehicule statut;

    @JsonIgnore
    @ManyToOne
    Agence agence;

    @JsonIgnore
    @OneToMany(mappedBy = "vehicule")
    List<Maintenance> maintenances = new ArrayList<>();

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(
            name = "vehicule_equipement",
            joinColumns = @JoinColumn(name = "vehicule_id"),
            inverseJoinColumns = @JoinColumn(name = "equipement_id")
    )
    List<Equipement> equipements = new ArrayList<>();

    @JsonIgnore
    @OneToMany(mappedBy = "vehicule")
    List<Reservation> reservations = new ArrayList<>();
}
