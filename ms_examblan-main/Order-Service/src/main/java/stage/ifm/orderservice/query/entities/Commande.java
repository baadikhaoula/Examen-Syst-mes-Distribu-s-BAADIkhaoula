package stage.ifm.orderservice.query.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Transient;
import lombok.*;
import stage.ifm.orderservice.commands.enums.StatusCommande;
import stage.ifm.orderservice.query.model.Customer;

import java.util.Date;
import java.util.List;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Commande {
    @Id
    private String commandeId;
    private Date date;
    private Date dateLivraison;
    private String adresseLivraison;
    private Integer quantite;
    private StatusCommande statusCommande;
    private String clientId;
    @OneToMany(mappedBy = "commande")

    private List<LigneCommande> ligneCommandes;

    @Transient
    private  Customer customer;
}
