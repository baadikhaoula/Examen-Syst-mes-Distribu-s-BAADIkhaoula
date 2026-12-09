package stage.ifm.inventoryservice.commands.commands;

import lombok.AllArgsConstructor;

import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import stage.ifm.inventoryservice.commands.enums.EtatP;

@Getter
@AllArgsConstructor
public class AddProductCommand {
    @TargetAggregateIdentifier
    private String productId;
    private String nom;
    private Double prix;
    private Integer quantite;
    private EtatP etatP;
    private String categoryId;
}
