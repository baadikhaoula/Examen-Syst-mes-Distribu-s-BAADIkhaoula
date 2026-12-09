package stage.ifm.orderservice.query.openfeign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import stage.ifm.orderservice.query.model.Customer;
import stage.ifm.orderservice.query.model.Product;

@FeignClient(name ="inventory-service")

public interface ProductRestClient {

    @GetMapping("/query/inventory/products/{id}")
    Product getProductById(@PathVariable String id );



}
