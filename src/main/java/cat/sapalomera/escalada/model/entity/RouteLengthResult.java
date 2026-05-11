package cat.sapalomera.escalada.model.entity;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class RouteLengthResult {
    private String routeName;
    private double totalLength;
    private String sectorName;
}
