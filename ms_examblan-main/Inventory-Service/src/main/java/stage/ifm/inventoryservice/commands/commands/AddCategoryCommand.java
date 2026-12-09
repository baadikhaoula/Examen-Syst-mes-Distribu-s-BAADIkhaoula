package stage.ifm.inventoryservice.commands.commands;


import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter @AllArgsConstructor
public class AddCategoryCommand {
    @TargetAggregateIdentifier
    private String categoryId;
    private String nom;
    private String description;
}
