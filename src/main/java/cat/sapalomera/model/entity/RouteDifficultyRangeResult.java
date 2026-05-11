package cat.sapalomera.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RouteDifficultyRangeResult {
    private String routeName;
    private String difficulty;
    private String sectorName;
    private String schoolName;
}
