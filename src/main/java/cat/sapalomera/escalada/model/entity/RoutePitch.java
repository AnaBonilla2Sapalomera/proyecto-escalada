package cat.sapalomera.escalada.model.entity;

import cat.sapalomera.escalada.model.enums.CardinalDirection;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoutePitch {
    private long id;
    private int pitchIndex;
    private double length;
    private CardinalDirection orientation;
    private String anchor;
    private String rockType;
    private long routeId;
}
