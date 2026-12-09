package stage.ifm.orderservice.query.handlers;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.axonframework.queryhandling.QueryUpdateEmitter;
import org.springframework.stereotype.Component;
import stage.ifm.orderservice.events.CommandeCreatedEvent;
import stage.ifm.orderservice.query.entities.Commande;
import stage.ifm.orderservice.query.entities.LigneCommande;
import stage.ifm.orderservice.query.repositories.CommandeRepository;
import stage.ifm.orderservice.query.repositories.LigneCommandeRepository;

import java.util.ArrayList;
import java.util.List;


@Slf4j
@Component
public class OrderEventHandler {
    private CommandeRepository commandeRepository;
    private LigneCommandeRepository ligneCommandeRepository;


    private QueryUpdateEmitter queryUpdateEmitter;

    public OrderEventHandler(CommandeRepository commandeRepository, LigneCommandeRepository ligneCommandeRepository, QueryUpdateEmitter queryUpdateEmitter) {
        this.commandeRepository = commandeRepository;
        this.ligneCommandeRepository = ligneCommandeRepository;
        this.queryUpdateEmitter = queryUpdateEmitter;
    }

    @EventHandler
    public void on(CommandeCreatedEvent event, EventMessage eventMessage) {
        log.info("================== Query Side CommandeCreatedEvent Received =========================");
        System.out.println("Hello");
        Commande commande = Commande.builder()
                .commandeId(event.getCommandeId())
                .date(event.getDate())
                .adresseLivraison(event.getAdresseLivraison())
                .quantite(event.getQuantite())
                .clientId(event.getClientId())
                .dateLivraison(event.getDateLivraison())
                .statusCommande(event.getStatusCommande())
                .build();
         commandeRepository.save(commande);


         List<LigneCommande> ligneCommandes = new ArrayList<LigneCommande>();

        event.getLigneCommandeRequestDTO().forEach(ligneCommandeRequestDTO -> {
            LigneCommande LigneCommandebuild = LigneCommande.builder()
                    .LigneCommandeId(ligneCommandeRequestDTO.LigneCommandeId())
                    .prixUnitaire(ligneCommandeRequestDTO.prixUnitaire())
                    .productId(ligneCommandeRequestDTO.productId())
                    .remise(ligneCommandeRequestDTO.remise())
                    .quantite(ligneCommandeRequestDTO.quantite())
                    .commande(commande)
                    .build();
            ligneCommandes.add(LigneCommandebuild);
            ligneCommandeRepository.save(LigneCommandebuild);
        });

        commande.setLigneCommandes(ligneCommandes);
        commandeRepository.save(commande);
    }
}
