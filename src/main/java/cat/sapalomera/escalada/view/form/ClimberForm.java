package cat.sapalomera.escalada.view.form;

import cat.sapalomera.escalada.model.entity.Climber;
import cat.sapalomera.escalada.model.enums.RouteType;
import cat.sapalomera.escalada.util.FormUtils;

import java.util.List;

public class ClimberForm {
    private final FormUtils formUtils;

    public ClimberForm(FormUtils formUtils) {
        this.formUtils = formUtils;
    }

    public Climber create() {
        var fullName = formUtils.askStringRequired("Nombre completo: ");
        var nickname = formUtils.askStringRequired("Nombre de usuario: ");
        var birthDate = formUtils.askDate("Fecha de nacimiento (YYYY-MM-DD): ");

        var routeTypes = List.of(RouteType.values());
        var preferredStyle = formUtils.askListOptions("Estilo favorito: ", routeTypes);

        return new Climber(0, fullName, nickname, birthDate, preferredStyle, null);
    }

    // permite editar apodo y estilo favorito
    public Climber modify(Climber climber) {
        var nickname = formUtils.askStringOrDefault("Nombre de usuario: ", climber.getNickname());

        var routeTypes = List.of(RouteType.values());
        var preferredStyle = formUtils.askListOptions("Estilo favorito: " + climber.getPreferredStyle(), routeTypes);

        return new Climber(climber.getId(), climber.getFullName(), nickname, climber.getBirthDate(), preferredStyle,
                climber.getMaxRouteId());
    }
}
