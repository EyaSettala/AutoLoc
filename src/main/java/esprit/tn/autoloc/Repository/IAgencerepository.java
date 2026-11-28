package esprit.tn.autoloc.Repository;

import esprit.tn.autoloc.Entities.Agence;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IAgencerepository extends JpaRepository<Agence, Long> {
}
