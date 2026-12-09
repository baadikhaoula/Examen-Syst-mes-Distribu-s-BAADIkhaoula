package stage.ifm.inventoryservice.query.handlers;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.axonframework.queryhandling.QueryUpdateEmitter;
import org.springframework.stereotype.Component;
import stage.ifm.inventoryservice.events.CategoryCreatedEvent;
import stage.ifm.inventoryservice.events.ProductCreatedEvent;
import stage.ifm.inventoryservice.query.entities.Category;
import stage.ifm.inventoryservice.query.entities.Product;
import stage.ifm.inventoryservice.query.repositories.CategoryRepository;
import stage.ifm.inventoryservice.query.repositories.ProductRepository;


@Slf4j
@Component
public class InventoryEventHandler {
    private CategoryRepository categoryRepository;
    private ProductRepository productRepository;


    private QueryUpdateEmitter queryUpdateEmitter;

    public InventoryEventHandler(CategoryRepository categoryRepository,ProductRepository productRepository, QueryUpdateEmitter queryUpdateEmitter) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
        this.queryUpdateEmitter = queryUpdateEmitter;
    }

    @EventHandler
    public void on(CategoryCreatedEvent event, EventMessage eventMessage) {
        log.info("================== Query Side CategoryCreatedEvent Received =========================");
        Category category = Category
                .builder()
                .categoryId(event.getCategoryId())
                .nom(event.getNom())
                .description(event.getDescription())
                .build();
        categoryRepository.save(category);
    }
    @EventHandler
    public void on(ProductCreatedEvent event, EventMessage eventMessage) {
        log.info("================== Query Side ProductCreatedEvent Received =========================");
        Product product = Product
                .builder()
                .productId(event.getProductId())
                .nom(event.getNom())
                .quantite(event.getQuantite())
                .prix(event.getPrix())
                .etatP(event.getEtatP())
                .category(categoryRepository.findById(event.getCategoryId()).orElse(null))
                .build();
       productRepository.save(product);
    }


}
