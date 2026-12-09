package stage.ifm.inventoryservice.commands.controllers;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;
import stage.ifm.inventoryservice.commands.commands.AddCategoryCommand;
import stage.ifm.inventoryservice.commands.commands.AddProductCommand;
import stage.ifm.inventoryservice.commands.dtos.AddNewCategoryRequestDTO;
import stage.ifm.inventoryservice.commands.dtos.AddNewProductRequestDTO;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/inventory")
public class InventoryCommandController {
    private CommandGateway commandGateway;
    private EventStore eventStore;

    public InventoryCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }
    @PostMapping("/produit/add")
    public CompletableFuture<String> addNewProduct(@RequestBody AddNewProductRequestDTO requestDTO){
        CompletableFuture<String> response = commandGateway.send(new AddProductCommand(
                UUID.randomUUID().toString(),
                requestDTO.nom(),
                requestDTO.prix(),
                requestDTO.quantite(),
                requestDTO.etat(),
                requestDTO.categoryId()
        ));
        return response;
    }

    @PostMapping("/category/add")
    public CompletableFuture<String> addNewCategory(@RequestBody AddNewCategoryRequestDTO requestDTO){
        CompletableFuture<String> response = commandGateway.send(new AddCategoryCommand(
                UUID.randomUUID().toString(),
                requestDTO.nom(),
                requestDTO.description()
        ));
        return response;
    }

    @ExceptionHandler(Exception.class)
    public String exceptionHandler(Exception exception){
        return exception.getMessage();
    }

    @GetMapping("/events/{productId}")
    public Stream eventStore(@PathVariable String productId){
        return eventStore.readEvents(productId).asStream();
    }

    @GetMapping("/events/{CategoryId}")
    public Stream eventStoreC(@PathVariable String CategoryId){
        return eventStore.readEvents(CategoryId).asStream();
    }


}
