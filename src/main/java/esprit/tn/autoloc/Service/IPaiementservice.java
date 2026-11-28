package esprit.tn.autoloc.Service;

import esprit.tn.autoloc.Entities.Paiement;

import java.util.List;

public interface IPaiementservice {
    Paiement findById(Long id);

    List<Paiement> findAll();
}