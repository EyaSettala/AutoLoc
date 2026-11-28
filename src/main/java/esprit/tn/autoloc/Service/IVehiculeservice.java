package esprit.tn.autoloc.Service;

import esprit.tn.autoloc.Entities.Vehicule;
import java.util.List;

public interface IVehiculeservice {
    Vehicule create(Vehicule entite);

    Vehicule findById(Long id);

    List<Vehicule> findAll();

    Vehicule update(Long id, Vehicule entite);

    void deleteById(Long id);
}
