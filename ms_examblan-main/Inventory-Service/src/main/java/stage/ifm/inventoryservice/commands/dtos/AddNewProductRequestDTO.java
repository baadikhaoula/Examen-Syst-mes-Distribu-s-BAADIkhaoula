package stage.ifm.inventoryservice.commands.dtos;

import stage.ifm.inventoryservice.commands.enums.EtatP;

public record AddNewProductRequestDTO(String nom, Double prix, Integer quantite, EtatP etat,String categoryId) {
}
