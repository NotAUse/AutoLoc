package tn.esprit.yassinezouari4iot3.Domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(exclude = {"reservation", "paiements"})
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
public class Contrat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idContrat;
    LocalDate dateSignature;
    BigDecimal montantTotal;
    boolean valide;

    @JsonIgnoreProperties("contrat")
    @OneToOne(mappedBy = "contrat")
    Reservation reservation;

    @JsonIgnoreProperties("contrat")
    @OneToMany(mappedBy = "contrat", cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    List<Paiement> paiements = new ArrayList<>();
}
