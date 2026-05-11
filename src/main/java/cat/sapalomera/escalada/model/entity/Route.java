package cat.sapalomera.escalada.model.entity;

import cat.sapalomera.escalada.model.enums.RouteStatus;
import cat.sapalomera.escalada.model.enums.RouteType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.Nullable;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Route {
    private long id;
    private String name;
    private RouteType routeType;
    private String difficulty;
    private RouteStatus status;
    @Nullable
    private LocalDate reopeningDate;
    private long sectorId;
    private long creatorId;
    private List<RoutePitch> routePitches;
}
