package stage.ifm.orderservice.query.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import stage.ifm.orderservice.query.entities.LigneCommande;

import java.util.List;

public interface LigneCommandeRepository extends JpaRepository<LigneCommande, String> {
    List<LigneCommande> findByCommande_CommandeId(String commandId);

}
