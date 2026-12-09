package stage.ifm.customerservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter @AllArgsConstructor
public class AddCustomerCommand {
    @TargetAggregateIdentifier
    private String id;
    private String nom;
    private String adresse;
    private String email;
    private String telephone;
}
