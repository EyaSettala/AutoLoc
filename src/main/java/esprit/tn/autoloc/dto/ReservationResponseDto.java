package esprit.tn.autoloc.DTO;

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

    private String clientNom;
    private String clientPrenom;

    private String vehiculeMarque;
    private String vehiculeModele;
    private String vehiculeImmatriculation;
}
