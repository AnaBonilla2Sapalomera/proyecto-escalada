package cat.sapalomera.escalada.view.form;

import cat.sapalomera.escalada.model.entity.Climber;
import cat.sapalomera.escalada.model.entity.Route;
import cat.sapalomera.escalada.model.entity.RoutePitch;
import cat.sapalomera.escalada.model.entity.Sector;
import cat.sapalomera.escalada.model.enums.CardinalDirection;
import cat.sapalomera.escalada.model.enums.RouteStatus;
import cat.sapalomera.escalada.model.enums.RouteType;
import cat.sapalomera.escalada.model.enums.TerrainType;
import cat.sapalomera.escalada.util.FormUtils;
import cat.sapalomera.escalada.util.RouteDifficultyInputValidator;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class RouteForm {
    private final FormUtils formUtils;

    public RouteForm(FormUtils formUtils) {
        this.formUtils = formUtils;
    }

    public Route create(Sector sector, List<Climber> climbers) {
        var name = formUtils.askStringRequired("Nombre de la vía: ");

        var routeTypes = List.of(RouteType.SPORT, RouteType.TRAD);
        var routeType = sector.getTerrainType() == TerrainType.ROCK
                ? formUtils.askListOptions("Tipo de vía: ", routeTypes)
                : RouteType.ICE;

        var difficultyValidator = new RouteDifficultyInputValidator(routeType == RouteType.ICE);
        var difficulty = formUtils.askWithValidator(difficultyValidator, "Dificultad: ");

        var statusTypes = List.of(RouteStatus.values());
        var status = formUtils.askListOptions("Estado: ", statusTypes);

        var reopeningDate = Optional.of(status)
                .filter(s -> s != RouteStatus.SUITABLE)
                .map(s -> formUtils.askDate("Fecha de reapertura: "))
                .orElse(null);

        var creatorMap = climbers.stream().collect(Collectors.toMap(
                Climber::getId,
                Climber::getNickname));
        var creatorId = formUtils.askOptions("Creador: ", creatorMap);

        var numberOfPitches = routeType == RouteType.SPORT
                ? 1
                : formUtils.askInteger("Número de largos: ", 1);

        var routePitches = showRoutePitchesForm(numberOfPitches, routeType);

        return new Route(0, name, routeType, difficulty, status, reopeningDate, sector.getId(), creatorId,
                routePitches);
    }

    // permite editar el nombre, dificultad, estado y fecha de reapertura
    public Route modify(Route route, long sectorId) {
        var name = formUtils.askStringOrDefault("Nombre de la vía: ", route.getName());

        var difficultyValidator = new RouteDifficultyInputValidator(route.getRouteType() == RouteType.ICE);
        var difficulty = formUtils.askWithValidatorOrDefault(difficultyValidator, "Dificultad: ",
                route.getDifficulty());

        var statusTypes = List.of(RouteStatus.values());
        var status = formUtils.askListOptions("Estado: [" + route.getStatus() + "] ", statusTypes);

        var reopeningDate = Optional.of(status)
                .filter(s -> s != RouteStatus.SUITABLE)
                .map(s -> formUtils.askDate("Fecha de reapertura: [" + route.getReopeningDate() + "]"))
                .orElse(null);

        return new Route(route.getId(), name, route.getRouteType(), difficulty, status, reopeningDate, sectorId,
                route.getCreatorId(), route.getRoutePitches());
    }

    private List<RoutePitch> showRoutePitchesForm(int quantity, RouteType routeType) {
        var anchors = getAnchorsForRoute(routeType);
        var rockTypes = List.of("Conglomerado", "Granito", "Caliza", "Arenisca", "Otros");
        var orientations = List.of(CardinalDirection.values());

        var minLength = routeType == RouteType.SPORT ? 5.0 : 15.0;
        var list = new ArrayList<RoutePitch>(quantity);

        for (var i = 0; i < quantity; i++) {
            formUtils.showMessage("Creación del largo " + (i + 1) + ":");

            var length = formUtils.askDouble("Longitud del largo (m): ", minLength, 30.0);
            var orientation = formUtils.askListOptions("Selecciona la orientación: ", orientations);
            var anchor = formUtils.askListOptions("Selecciona el anclaje: ", anchors);
            var rockType = formUtils.askListOptions("Selecciona tipo de roca: ", rockTypes);

            list.add(new RoutePitch(
                    0,
                    i + 1,
                    length,
                    orientation,
                    anchor,
                    rockType,
                    0));
        }
        return list;
    }

    private List<String> getAnchorsForRoute(RouteType routeType) {
        return switch (routeType) {
            case SPORT -> List.of("Spits", "Parabolts", "Químicos");
            case TRAD ->
                List.of("Friends", "Tascones", "Bagas", "Pitones", "Tricams", "Big Bros", "Spits",
                        "Parabolts",
                        "Químicos");
            case ICE -> List.of("Friends", "Tascones", "Bagas", "Pitones", "Tricams", "Big Bros");
        };
    }
}
