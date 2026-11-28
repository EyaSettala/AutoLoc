package esprit.tn.autoloc.Repository;

import esprit.tn.autoloc.Entities.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IVehiculerepository extends JpaRepository<Vehicule, Long> {
}
