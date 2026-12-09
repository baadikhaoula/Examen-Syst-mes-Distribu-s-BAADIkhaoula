package stage.ifm.orderservice.commands.aggregates;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import stage.ifm.orderservice.commands.commands.AddCommandeCommand;
import stage.ifm.orderservice.commands.dtos.LigneCommandeRequestDTO;
import stage.ifm.orderservice.commands.enums.StatusCommande;
import stage.ifm.orderservice.events.CommandeCreatedEvent;

import java.util.Date;
import java.util.List;

@Aggregate
public class OrderAggregate {
    @AggregateIdentifier
    private String commandeId;
    private Date date;
    private Date dateLivraison;
    private String adresseLivraison;
    private Integer quantite;
    private StatusCommande statusCommande;
    private String clientId;
    private List<LigneCommandeRequestDTO> ligneCommandeRequestDTO;

    public OrderAggregate() {}

    @CommandHandler
    public OrderAggregate(AddCommandeCommand command){
        AggregateLifecycle.apply(new CommandeCreatedEvent(
               command.getCommandeId(),
                command.getDate(),
                command.getDateLivraison(),
                command.getAdresseLivraison(),
                command.getQuantite(),
                command.getStatusCommande(),
                command.getClientId(),
                command.getLigneCommandeRequestDTO()
        ));
    }

    @EventSourcingHandler
    public void on(CommandeCreatedEvent event){
        this.commandeId = event.getCommandeId();
        this.date = event.getDate();
        this.dateLivraison = event.getDateLivraison();
        this.adresseLivraison = event.getAdresseLivraison();
        this.quantite = event.getQuantite();
        this.statusCommande = event.getStatusCommande();
        this.clientId = event.getClientId();
        this.ligneCommandeRequestDTO = event.getLigneCommandeRequestDTO();
    }
}
