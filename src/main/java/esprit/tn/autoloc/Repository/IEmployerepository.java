package esprit.tn.autoloc.Repository;

import esprit.tn.autoloc.Entities.Employe;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IEmployerepository extends JpaRepository<Employe, Long> {
}
