package stage.ifm.customerservice.commands.aggregates;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import stage.ifm.customerservice.commands.commands.AddCustomerCommand;
import stage.ifm.customerservice.events.CustomerCreatedEvent;

@Aggregate
public class CustomerAggregate {
    @AggregateIdentifier
    private String customerId;
    private String nom;
    private String adresse;
    private String email;
    private String telephone;

    public CustomerAggregate() {}

    @CommandHandler
    public CustomerAggregate(AddCustomerCommand command){
        AggregateLifecycle.apply(new CustomerCreatedEvent(
                command.getId(),
                command.getNom(),
                command.getAdresse(),
                command.getEmail(),
                command.getTelephone()
        ));
    }

    @EventSourcingHandler
    public void on(CustomerCreatedEvent event){
        this.customerId = event.getId();
        this.nom = event.getNom();
        this.adresse = event.getAdresse();
        this.email = event.getEmail();
        this.telephone = event.getTelephone();
    }
}
