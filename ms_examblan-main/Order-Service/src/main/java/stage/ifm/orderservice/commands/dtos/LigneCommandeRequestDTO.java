package stage.ifm.orderservice.commands.dtos;

public record LigneCommandeRequestDTO(String LigneCommandeId,Integer quantite, Double prixUnitaire,Double remise,String productId) {
}
