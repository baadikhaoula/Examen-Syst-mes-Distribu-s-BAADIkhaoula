package stage.ifm.analyticsservice.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import stage.ifm.analyticsservice.events.OrderEvent;

import java.util.function.Consumer;

@Configuration
public class OrderConsumerConfig {

    @Bean
    public Consumer<OrderEvent> orderConsumer() {

        return event -> {

            System.out.println("========== NOUVELLE COMMANDE ==========");

            System.out.println("ID : " + event.orderId());

            System.out.println("Montant : " + event.totalAmount());

            System.out.println("Date : " + event.date());

            System.out.println("=======================================");
        };
    }
}