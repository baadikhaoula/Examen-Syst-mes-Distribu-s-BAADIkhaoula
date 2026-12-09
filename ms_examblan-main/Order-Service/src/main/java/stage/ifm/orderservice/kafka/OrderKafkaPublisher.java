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

        OrderEvent orderEvent = new OrderEvent(
                event.getCommandeId(),
                event.getTotalAmount(),
                Instant.now()
        );

        boolean result = streamBridge.send(
                "orders-out-0",
                orderEvent
        );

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
