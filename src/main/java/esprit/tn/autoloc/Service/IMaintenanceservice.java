package esprit.tn.autoloc.Service;

import esprit.tn.autoloc.Entities.Maintenance;

import java.util.List;

public interface IMaintenanceservice {
    Maintenance create(Maintenance entite);

    Maintenance findById(Long id);

    List<Maintenance> findAll();

    Maintenance update(Long id, Maintenance entite);

    void deleteById(Long id);
}