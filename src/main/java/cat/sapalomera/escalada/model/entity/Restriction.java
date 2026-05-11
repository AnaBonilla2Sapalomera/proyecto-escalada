package cat.sapalomera.escalada.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.Nullable;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Restriction {
    private long id;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    @Nullable
    private Long sectorId;
    @Nullable
    private Long routeId;
}
