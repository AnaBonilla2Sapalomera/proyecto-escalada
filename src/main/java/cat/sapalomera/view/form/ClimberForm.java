package cat.sapalomera.view.form;

import cat.sapalomera.model.entity.Climber;
import cat.sapalomera.model.enums.RouteType;
import cat.sapalomera.util.FormUtils;

import java.util.List;

public class ClimberForm {
    private final FormUtils formUtils;

    public ClimberForm(FormUtils formUtils) {
        this.formUtils = formUtils;
    }

    public Climber show() {
        var fullName = formUtils.askStringRequired("Nombre completo: ");
        var nickname = formUtils.askStringRequired("Nombre de usuario: ");
        var birthDate = formUtils.askDate("Fecha de nacimiento (YYYY-MM-DD): ");

        var routeTypes = List.of(RouteType.values());
        var preferredStyle = formUtils.askListOptions("Estilo favorito: ", routeTypes);

        return new Climber(0, fullName, nickname, birthDate, preferredStyle);
    }
}
