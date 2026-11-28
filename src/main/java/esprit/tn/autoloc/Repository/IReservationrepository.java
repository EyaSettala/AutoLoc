package esprit.tn.autoloc.Repository;

import esprit.tn.autoloc.Entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IReservationrepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByClientIdClient(Long idClient);
}
