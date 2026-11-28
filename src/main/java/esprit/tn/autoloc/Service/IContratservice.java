package esprit.tn.autoloc.Service;

import esprit.tn.autoloc.Entities.Contrat;

import java.util.List;

public interface IContratservice {
    Contrat create(Contrat entite);

    Contrat findById(Long id);

    List<Contrat> findAll();

    Contrat update(Long id, Contrat entite);

    void deleteById(Long id);
}
