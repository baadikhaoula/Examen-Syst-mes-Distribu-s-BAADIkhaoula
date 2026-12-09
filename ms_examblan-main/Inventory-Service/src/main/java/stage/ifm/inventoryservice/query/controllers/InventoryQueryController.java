package stage.ifm.inventoryservice.query.controllers;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import stage.ifm.inventoryservice.query.entities.Category;
import stage.ifm.inventoryservice.query.entities.Product;
import stage.ifm.inventoryservice.query.queries.GetAllCategoryQuery;
import stage.ifm.inventoryservice.query.queries.GetAllProductQuery;
import stage.ifm.inventoryservice.query.queries.GetProductQuery;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/inventory")
public class InventoryQueryController {

    private QueryGateway  queryGateway;

    public InventoryQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/products/all")
    public CompletableFuture<List<Product>> getAllProduct(){

        CompletableFuture<List<Product>> response = queryGateway.query(
                new GetAllProductQuery(),
                ResponseTypes.multipleInstancesOf(Product.class));
        return response;
    }

    @GetMapping("/categories/all")
    public CompletableFuture<List<Category>> getAllCategory(){

        CompletableFuture<List<Category>> response = queryGateway.query(
                new GetAllCategoryQuery(),
                ResponseTypes.multipleInstancesOf(Category.class));
        return response;
    }

    @GetMapping("/products/{id}")
    public CompletableFuture<Product> getProduit(@PathVariable String id){
        CompletableFuture<Product> response = queryGateway.query(new GetProductQuery(id), ResponseTypes.instanceOf(Product.class));
        return response;
    }


}
