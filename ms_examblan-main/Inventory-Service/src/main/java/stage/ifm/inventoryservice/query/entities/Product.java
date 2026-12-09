package stage.ifm.inventoryservice.query.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.*;
import stage.ifm.inventoryservice.commands.enums.EtatP;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    @Id
    private String productId;
    private String nom;
    private Double prix;
    private Integer quantite;
    private EtatP etatP;
    @ManyToOne
    private Category category;

}
