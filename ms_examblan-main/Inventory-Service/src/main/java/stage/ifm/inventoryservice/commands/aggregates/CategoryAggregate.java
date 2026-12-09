package stage.ifm.inventoryservice.commands.aggregates;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import stage.ifm.inventoryservice.commands.commands.AddCategoryCommand;
import stage.ifm.inventoryservice.events.CategoryCreatedEvent;

@Aggregate
public class CategoryAggregate {
    @AggregateIdentifier
    private String categoryId;
    private String nom;
    private String description;

    public CategoryAggregate() {}

    @CommandHandler
    public CategoryAggregate(AddCategoryCommand command){
        AggregateLifecycle.apply(new CategoryCreatedEvent(
               command.getCategoryId(),
                command.getNom(),
                command.getDescription()
        ));
    }

    @EventSourcingHandler
    public void on(CategoryCreatedEvent event){
        this.categoryId = event.getCategoryId();
        this.nom = event.getNom();
        this.description = event.getDescription();
    }
}
