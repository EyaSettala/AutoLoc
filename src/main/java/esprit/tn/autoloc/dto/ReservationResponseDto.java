package esprit.tn.autoloc.web.dto;

import esprit.tn.autoloc.Entities.StatutReservation;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class ReservationResponseDto {

    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;

    // Client info
    private String clientNom;
    private String clientPrenom;

    // Vehicule info
    private String vehiculeMarque;
    private String vehiculeModele;
    private String vehiculeImmatriculation;
}
