package esprit.tn.autoloc.Service;

import esprit.tn.autoloc.Entities.Reservation;
import esprit.tn.autoloc.web.dto.ReservationResponseDto;

import java.util.List;

public interface IReservationservice {
    Reservation create(Reservation entite);

    Reservation findById(Long id);

    List<Reservation> findAll();

    Reservation update(Long id, Reservation entite);

    void deleteById(Long id);

    List<ReservationResponseDto> findAllDto();

    List<ReservationResponseDto> findByClientId(Long idClient);
}