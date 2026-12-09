package stage.ifm.orderservice.commands.controllers;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;
import stage.ifm.orderservice.commands.commands.AddCommandeCommand;
import stage.ifm.orderservice.commands.dtos.AddNewCommandeRequestDTO;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/order/commande")
public class OrderCommandController {
    private CommandGateway commandGateway;
    private EventStore eventStore;

    public OrderCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }
    @PostMapping("/add")
    public CompletableFuture<String> addNewProduct(@RequestBody AddNewCommandeRequestDTO requestDTO){

        CompletableFuture<String> response = commandGateway.send(new AddCommandeCommand(
                UUID.randomUUID().toString(),
                requestDTO.date(),
                requestDTO.dateLivraison(),
                requestDTO.adresseLivraison(),
                requestDTO.quantite(),
                requestDTO.statusCommande(),
                requestDTO.clientId(),
                requestDTO.ligneCommandeRequestDTO()

        ));
        return response;
    }



    @ExceptionHandler(Exception.class)
    public String exceptionHandler(Exception exception){
        return exception.getMessage();
    }

    @GetMapping("/events/{commandeId}")
    public Stream eventStore(@PathVariable String commandeId){
        return eventStore.readEvents(commandeId).asStream();
    }



}
