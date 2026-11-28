package esprit.tn.autoloc.Repository;

import esprit.tn.autoloc.Entities.Equipement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IEquipementRepository extends JpaRepository<Equipement, Long> {
}
