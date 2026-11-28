package esprit.tn.autoloc.Service;

import esprit.tn.autoloc.Entities.Equipement;

import java.util.List;

public interface IEquipementservice {
    Equipement create(Equipement entite);

    Equipement findById(Long id);

    List<Equipement> findAll();

    Equipement update(Long id, Equipement entite);

    void deleteById(Long id);
}