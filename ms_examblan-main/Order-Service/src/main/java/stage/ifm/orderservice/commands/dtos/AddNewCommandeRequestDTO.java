package stage.ifm.orderservice.commands.dtos;


import stage.ifm.orderservice.commands.enums.StatusCommande;

import java.util.Date;
import java.util.List;

public record AddNewCommandeRequestDTO(Date date, Date dateLivraison, String adresseLivraison, Integer quantite,
                                       StatusCommande statusCommande, String clientId, List<LigneCommandeRequestDTO> ligneCommandeRequestDTO) {
}
