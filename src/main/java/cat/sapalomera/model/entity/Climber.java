package cat.sapalomera.model.entity;

import cat.sapalomera.model.enums.RouteType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Climber {
    private long id;
    private String fullName;
    private String nickname;
    private LocalDate birthDate;
    private RouteType preferredStyle;
}
