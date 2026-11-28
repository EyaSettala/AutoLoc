package esprit.tn.autoloc.Service;

import esprit.tn.autoloc.Entities.Employe;

import java.util.List;

public interface IEmployeservice {
    Employe create(Employe entite);

    Employe findById(Long id);

    List<Employe> findAll();

    Employe update(Long id, Employe entite);

    void deleteById(Long id);
}
