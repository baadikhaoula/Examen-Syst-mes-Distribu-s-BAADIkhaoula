package stage.ifm.orderservice.query.handlers;

import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;
import stage.ifm.orderservice.query.entities.Commande;
import stage.ifm.orderservice.query.entities.LigneCommande;
import stage.ifm.orderservice.query.model.Customer;
import stage.ifm.orderservice.query.model.Product;
import stage.ifm.orderservice.query.openfeign.CustomerRestClient;
import stage.ifm.orderservice.query.openfeign.ProductRestClient;
import stage.ifm.orderservice.query.queries.GetAllCommandeQuery;
import stage.ifm.orderservice.query.repositories.CommandeRepository;


import java.util.List;

@Component
public class OrderQueryHandler {
    private CommandeRepository commandeRepository;

    private CustomerRestClient customerRestClient;

    private ProductRestClient productRestClient;

    public OrderQueryHandler(CommandeRepository commandeRepository, ProductRestClient productRestClient, CustomerRestClient customerRestClient) {
        this.commandeRepository = commandeRepository;
        this.productRestClient = productRestClient;
        this.customerRestClient = customerRestClient;
    }

    @QueryHandler
    public List<Commande> on(GetAllCommandeQuery query){
       List<Commande> commandes = commandeRepository.findAll();

       commandes.forEach(commande -> {
           Customer customer = customerRestClient.getClientById(commande.getClientId());

           commande.setCustomer(customer);

           List<LigneCommande> ligneCommandes = commande.getLigneCommandes();

           ligneCommandes.forEach(ligneCommande -> {
                Product product = productRestClient.getProductById(ligneCommande.getProductId());
                ligneCommande.setProduct(product);
           });
           commande.setLigneCommandes(ligneCommandes);
       });

       return commandes;
    }






}
