package esprit.tn.autoloc.DTO;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ClientResponseDto {

    private Long idClient;
    private String nom;
    private String prenom;
    private String telephone;
}
