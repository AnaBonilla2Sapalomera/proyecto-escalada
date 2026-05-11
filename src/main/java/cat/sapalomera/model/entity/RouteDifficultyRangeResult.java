package cat.sapalomera.model.entity;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class RouteDifficultyRangeResult {
    private String routeName;
    private String difficulty;
    private String sectorName;
    private String schoolName;
}
