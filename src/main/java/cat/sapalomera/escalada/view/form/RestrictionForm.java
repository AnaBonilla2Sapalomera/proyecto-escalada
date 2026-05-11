package cat.sapalomera.escalada.view.form;

import cat.sapalomera.escalada.model.entity.Restriction;
import cat.sapalomera.escalada.util.FormUtils;
import org.jetbrains.annotations.Nullable;

public class RestrictionForm {
    private final FormUtils formUtils;

    public RestrictionForm(FormUtils formUtils) {
        this.formUtils = formUtils;
    }

    public Restriction show(@Nullable Long sectorId, @Nullable Long routeId) {
        var description = formUtils.askStringRequired("Descripción de la restricción: ");
        var startDate = formUtils.askDate("Fecha de inicio (YYYY-MM-DD): ");
        var endDate = formUtils.askDate("Fecha de fin (YYYY-MM-DD): ");

        while (endDate.isBefore(startDate)) {
            formUtils.showMessage("La fecha de fin no puede ser anterior a la fecha de inicio.");
            startDate = formUtils.askDate("Fecha de inicio (YYYY-MM-DD): ");
            endDate = formUtils.askDate("Fecha de fin (YYYY-MM-DD): ");
        }

        return new Restriction(0, description, startDate, endDate, sectorId, routeId);
    }
}
