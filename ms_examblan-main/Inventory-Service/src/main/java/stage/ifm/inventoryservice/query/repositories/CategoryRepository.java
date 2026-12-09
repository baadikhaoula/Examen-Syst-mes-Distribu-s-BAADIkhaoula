package stage.ifm.inventoryservice.query.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import stage.ifm.inventoryservice.query.entities.Category;

public interface CategoryRepository extends JpaRepository<Category, String> {
}
