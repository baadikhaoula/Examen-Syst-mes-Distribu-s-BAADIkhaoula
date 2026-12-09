package stage.ifm.orderservice.query.model;

import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class Product {
    private String productId;
    private String nom;
    private Double prix;
    private Integer quantite;
    private EtatP etatP;

    private Category category;
}
