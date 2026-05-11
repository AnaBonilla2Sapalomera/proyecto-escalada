package cat.sapalomera.escalada.model.entity;

import cat.sapalomera.escalada.model.enums.RouteType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

import org.jetbrains.annotations.Nullable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Climber {
    private long id;
    private String fullName;
    private String nickname;
    private LocalDate birthDate;
    private RouteType preferredStyle;
    @Nullable
    private Long maxRouteId;
}
