package esprit.tn.autoloc.Service;

import esprit.tn.autoloc.Entities.Client;
import esprit.tn.autoloc.DTO.ClientRequestDto;
import esprit.tn.autoloc.DTO.ClientResponseDto;

import java.util.List;

public interface IClientservice {
    ClientResponseDto create(ClientRequestDto dto);
    ClientResponseDto findById(Long id);
    List<Client> findAll();
    Client update(Long id, Client entite);
    void deleteById(Long id);
}