package stage.ifm.inventoryservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CategoryCreatedEvent {
    private String categoryId;
    private String nom;
    private String description;
}
