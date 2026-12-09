package stage.ifm.orderservice.query.openfeign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import stage.ifm.orderservice.query.model.Customer;

@FeignClient(name = "customer-service")
public interface CustomerRestClient {


    @GetMapping("/query/customers/customers/{id}")
    Customer getClientById(@PathVariable("id") String id);


}
