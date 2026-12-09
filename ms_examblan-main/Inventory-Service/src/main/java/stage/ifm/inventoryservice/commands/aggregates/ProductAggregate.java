package stage.ifm.inventoryservice.commands.aggregates;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import stage.ifm.inventoryservice.commands.commands.AddProductCommand;
import stage.ifm.inventoryservice.commands.enums.EtatP;
import stage.ifm.inventoryservice.events.ProductCreatedEvent;

@Aggregate
public class ProductAggregate {
    @AggregateIdentifier
    private String productId;
    private String nom;
    private Double prix;
    private Integer quantite;
    private EtatP etatP;
    private String categoryId;

    public ProductAggregate() {}

    @CommandHandler
    public ProductAggregate(AddProductCommand command){

        AggregateLifecycle.apply(new ProductCreatedEvent(
                command.getProductId(),
                command.getNom(),
                command.getPrix(),
                command.getQuantite(),
                command.getEtatP(),
                command.getCategoryId()
        ));
    }

    @EventSourcingHandler
    public void on(ProductCreatedEvent event){
       this.productId = event.getProductId();
       this.nom = event.getNom();
       this.prix = event.getPrix();
       this.quantite = event.getQuantite();
       this.etatP = event.getEtatP();
       this.categoryId = event.getCategoryId();
    }
}
