package cat.sapalomera.escalada.model.entity;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SchoolRestrictionResult {
    private String schoolName;
    private String restrictionDescription;
    private String startDate;
    private String endDate;
}
