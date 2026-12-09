package stage.ifm.inventoryservice.query.handlers;

import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;
import stage.ifm.inventoryservice.query.entities.Category;
import stage.ifm.inventoryservice.query.entities.Product;
import stage.ifm.inventoryservice.query.queries.GetAllCategoryQuery;
import stage.ifm.inventoryservice.query.queries.GetAllProductQuery;
import stage.ifm.inventoryservice.query.queries.GetProductQuery;
import stage.ifm.inventoryservice.query.repositories.CategoryRepository;
import stage.ifm.inventoryservice.query.repositories.ProductRepository;

import java.util.List;

@Component
public class InventoryQueryHandler {
    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    public InventoryQueryHandler(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @QueryHandler
    public List<Product> on(GetAllProductQuery query){
        return productRepository.findAll();
    }

    @QueryHandler
    public List<Category> on(GetAllCategoryQuery query){
        return categoryRepository.findAll();
    }


    @QueryHandler
    public Product on(GetProductQuery query){
        return productRepository.findById(query.getId()).orElse(null);
    }
}
