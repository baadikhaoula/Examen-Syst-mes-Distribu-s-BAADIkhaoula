package stage.ifm.orderservice.query.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import stage.ifm.orderservice.query.entities.Commande;


public interface CommandeRepository extends JpaRepository<Commande, String> {
}
