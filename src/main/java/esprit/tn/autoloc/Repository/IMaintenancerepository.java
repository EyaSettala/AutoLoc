package esprit.tn.autoloc.Repository;

import esprit.tn.autoloc.Entities.Maintenance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IMaintenancerepository extends JpaRepository<Maintenance, Long> {
}
