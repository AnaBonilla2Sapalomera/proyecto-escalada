package cat.sapalomera.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RouteLengthResult {
    private String routeName;
    private double totalLength;
    private String sectorName;
}
