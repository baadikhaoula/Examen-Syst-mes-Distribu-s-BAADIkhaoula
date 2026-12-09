package stage.ifm.orderservice.events;


import lombok.Getter;
import lombok.NoArgsConstructor;
import stage.ifm.orderservice.commands.dtos.LigneCommandeRequestDTO;
import stage.ifm.orderservice.commands.enums.StatusCommande;

import java.util.Date;
import java.util.List;

@Getter

@NoArgsConstructor
public class CommandeCreatedEvent {

    private String commandeId;
    private Date date;
    private Date dateLivraison;
    private String adresseLivraison;
    private Integer quantite;
    private StatusCommande statusCommande;
    private String clientId;
    private List<LigneCommandeRequestDTO> ligneCommandeRequestDTO;
    private Double totalAmount;

    public CommandeCreatedEvent(
            String commandeId,
            Date date,
            Date dateLivraison,
            String adresseLivraison,
            Integer quantite,
            StatusCommande statusCommande,
            String clientId,
            List<LigneCommandeRequestDTO> ligneCommandeRequestDTO) {

        this.commandeId = commandeId;
        this.date = date;
        this.dateLivraison = dateLivraison;
        this.adresseLivraison = adresseLivraison;
        this.quantite = quantite;
        this.statusCommande = statusCommande;
        this.clientId = clientId;
        this.ligneCommandeRequestDTO = ligneCommandeRequestDTO;

        // Calcul automatique du montant total
        this.totalAmount = ligneCommandeRequestDTO.stream()
                .mapToDouble(ligne ->
                        ligne.prixUnitaire() * ligne.quantite()
                                * (1 - ligne.remise() / 100.0)
                )
                .sum();
    }
}

