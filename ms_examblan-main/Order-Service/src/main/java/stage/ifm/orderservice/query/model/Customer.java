package stage.ifm.orderservice.query.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class Customer {
    private String customerId;
    private String nom;
    private String adresse;
    private String email;
    private String telephone;
}
