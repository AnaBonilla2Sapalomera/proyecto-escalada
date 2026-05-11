package cat.sapalomera.escalada.model.entity;

import cat.sapalomera.escalada.model.enums.Popularity;
import cat.sapalomera.escalada.model.enums.TerrainType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Sector {
    private long id;
    private String name;
    private double latitude;
    private double longitude;
    private String accessInstructions;
    private Popularity popularity;
    private TerrainType terrainType;
    private long schoolId;
}
