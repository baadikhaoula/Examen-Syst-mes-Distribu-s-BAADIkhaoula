package stage.ifm.orderservice.commands.commands;


import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import stage.ifm.orderservice.commands.dtos.LigneCommandeRequestDTO;
import stage.ifm.orderservice.commands.enums.StatusCommande;

import java.util.Date;
import java.util.List;

@Getter @AllArgsConstructor
public class AddCommandeCommand {
    @TargetAggregateIdentifier
    private String commandeId;
    private Date date;
    private Date dateLivraison;
    private String adresseLivraison;
    private Integer quantite;
    private StatusCommande statusCommande;
    private String clientId;
    private List<LigneCommandeRequestDTO> ligneCommandeRequestDTO;
}
