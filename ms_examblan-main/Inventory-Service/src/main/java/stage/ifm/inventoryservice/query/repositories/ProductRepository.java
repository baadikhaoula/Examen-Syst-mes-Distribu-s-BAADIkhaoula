package stage.ifm.inventoryservice.query.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import stage.ifm.inventoryservice.query.entities.Product;

public interface ProductRepository extends JpaRepository<Product, String> {
}
