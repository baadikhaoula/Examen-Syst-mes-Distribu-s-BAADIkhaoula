package stage.ifm.customerservice.query.handlers;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.axonframework.queryhandling.QueryUpdateEmitter;
import org.springframework.stereotype.Component;
import stage.ifm.customerservice.events.CustomerCreatedEvent;
import stage.ifm.customerservice.query.entities.Customer;
import stage.ifm.customerservice.query.repositories.CustomerRepository;


@Slf4j
@Component

public class AccountEventHandler {
    private CustomerRepository customerRepository;


    private QueryUpdateEmitter queryUpdateEmitter;

    public AccountEventHandler(CustomerRepository customerRepository, QueryUpdateEmitter queryUpdateEmitter) {
        this.customerRepository = customerRepository;
        this.queryUpdateEmitter = queryUpdateEmitter;
    }

    @EventHandler
    public void on(CustomerCreatedEvent event, EventMessage eventMessage) {
        log.info("================== Query Side AccountCreatedEvent Received =========================");
        Customer customer = Customer
                .builder()
                .customerId(event.getId())
                .nom(event.getNom())
                .adresse(event.getAdresse())
                .email(event.getEmail())
                .telephone(event.getTelephone())
                .build();
        customerRepository.save(customer);
    }


}
