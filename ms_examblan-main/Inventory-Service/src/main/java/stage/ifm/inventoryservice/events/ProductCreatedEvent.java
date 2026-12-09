package stage.ifm.inventoryservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import stage.ifm.inventoryservice.commands.enums.EtatP;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ProductCreatedEvent {
    private String productId;
    private String nom;
    private Double prix;
    private Integer quantite;
    private EtatP etatP;
    private String categoryId;
}
