package cat.sapalomera.escalada.model.entity;

import cat.sapalomera.escalada.model.enums.Popularity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class School {
    private long id;
    private String name;
    private String location;
    private String accessInstructions;
    private Popularity popularity;
}
