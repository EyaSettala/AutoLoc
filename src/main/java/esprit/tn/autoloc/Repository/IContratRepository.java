package esprit.tn.autoloc.Repository;

import esprit.tn.autoloc.Entities.Contrat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IContratRepository extends JpaRepository<Contrat, Long> {
}
