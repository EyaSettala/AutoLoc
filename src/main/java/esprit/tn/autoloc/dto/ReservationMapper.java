package esprit.tn.autoloc.DTO;

import esprit.tn.autoloc.Entities.Reservation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ReservationMapper {

    @Mapping(source = "client.nom",              target = "clientNom")
    @Mapping(source = "client.prenom",           target = "clientPrenom")
    @Mapping(source = "vehicule.marque",         target = "vehiculeMarque")
    @Mapping(source = "vehicule.modele",         target = "vehiculeModele")
    @Mapping(source = "vehicule.immatriculation",target = "vehiculeImmatriculation")
    ReservationResponseDto toResponseDto(Reservation reservation);
}
