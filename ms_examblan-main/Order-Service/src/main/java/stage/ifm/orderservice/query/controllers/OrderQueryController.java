package stage.ifm.orderservice.query.controllers;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import stage.ifm.orderservice.query.entities.Commande;
import stage.ifm.orderservice.query.queries.GetAllCommandeQuery;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/order")
public class OrderQueryController {

    private QueryGateway  queryGateway;

    public OrderQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/all")
    public CompletableFuture<List<Commande>> getAllProduct(){

        CompletableFuture<List<Commande>> response = queryGateway.query(
                new GetAllCommandeQuery(),
                ResponseTypes.multipleInstancesOf(Commande.class));
        return response;
    }



}
