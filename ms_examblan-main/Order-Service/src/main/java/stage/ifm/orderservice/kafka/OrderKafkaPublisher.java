package stage.ifm.orderservice.kafka;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Component;
import stage.ifm.orderservice.events.CommandeCreatedEvent;

import java.time.Instant;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderKafkaPublisher {

    private final StreamBridge streamBridge;

    @EventHandler
    public void on(CommandeCreatedEvent event) {

        // 1. Transformer l'événement Axon en DTO
        OrderEvent orderEvent = new OrderEvent(
                event.getCommandeId(),
                event.getTotalAmount(),
                Instant.now()
        );

        // 2. Envoyer le DTO vers Kafka
        boolean result = streamBridge.send(
                "orders-out-0",
                orderEvent
        );

        // 3. Vérifier le résultat
        if (result) {
            log.info("Commande publiée dans Kafka : {}",
                    event.getCommandeId());
        } else {
            log.error("Échec de publication de la commande : {}",
                    event.getCommandeId());
            throw new IllegalStateException(
                    "Impossible de publier la commande dans Kafka"
            );
        }
    }
}
