package cat.sapalomera.view.form;

import cat.sapalomera.model.entity.Climber;
import cat.sapalomera.model.entity.Route;
import cat.sapalomera.model.entity.RoutePitch;
import cat.sapalomera.model.entity.Sector;
import cat.sapalomera.model.enums.CardinalDirection;
import cat.sapalomera.model.enums.RouteStatus;
import cat.sapalomera.model.enums.RouteType;
import cat.sapalomera.model.enums.TerrainType;
import cat.sapalomera.util.FormUtils;
import cat.sapalomera.util.RouteDifficultyInputValidator;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class RouteForm {
    private final FormUtils formUtils;

    public RouteForm(FormUtils formUtils) {
        this.formUtils = formUtils;
    }

    public Route show(Sector sector, List<Climber> climbers) {
        var name = formUtils.askStringRequired("Nombre de la vía: ");

        var routeTypes = List.of(RouteType.SPORT, RouteType.TRAD);
        var routeType = sector.getTerrainType() == TerrainType.ROCK
                ? formUtils.askListOptions("Tipo de vía: ", routeTypes)
                : RouteType.ICE;

        var difficultyValidator = new RouteDifficultyInputValidator(routeType);
        var difficulty = formUtils.askWithValidator(difficultyValidator, "Dificultad: ");

        var statusTypes = List.of(RouteStatus.values());
        var status = formUtils.askListOptions("Estado: ", statusTypes);

        var reopeningDate = Optional.of(status)
                .filter(s -> s != RouteStatus.SUITABLE)
                .map(s -> formUtils.askDate("Fecha de reapertura: "))
                .orElse(null);

        var creatorMap = climbers.stream().collect(Collectors.toMap(
                Climber::getId,
                Climber::getNickname
        ));
        var creatorId = formUtils.askOptions("Creador: ", creatorMap);

        var numberOfPitches = routeType == RouteType.SPORT
                ? 1
                : formUtils.askPositiveInt("Número de largos: ");

        var routePitches = showRoutePitchesForm(numberOfPitches, routeType);

        return new Route(0, name, routeType, difficulty, status, reopeningDate, sector.getId(), creatorId, routePitches);
    }

    public Route modify(Sector sector, Route route, List<Climber> climbers) {
        var routeId = route.getId();
        var name = formUtils.askStringOrDefault("Nombre de la vía: ", route.getName());

        var routeTypes = List.of(RouteType.SPORT, RouteType.TRAD);
        var routeType = sector.getTerrainType() == TerrainType.ROCK
                ? formUtils.askListOptions("Tipo de vía: " + route.getRouteType(), routeTypes)
                : RouteType.ICE;

        var difficultyValidator = new RouteDifficultyInputValidator(routeType);
        var difficulty = formUtils.askWithValidatorOrDefault(difficultyValidator, "Dificultad: ", route.getDifficulty());

        var statusTypes = List.of(RouteStatus.values());
        var status = formUtils.askListOptions("Estado: " + route.getStatus(), statusTypes);

        var reopeningDate = Optional.of(status)
                .filter(s -> s != RouteStatus.SUITABLE)
                .map(s -> formUtils.askDateOrdefault("Fecha de reapertura: ", route.getReopeningDate()))
                .orElse(null);

        var creatorMap = climbers.stream().collect(Collectors.toMap(
                Climber::getId,
                Climber::getNickname
        ));
        var creatorId = formUtils.askOptions("Creador: " + (creatorMap.entrySet().stream()
                        .filter(e -> e.getKey() == route.getCreatorId())
                        .map(Map.Entry::getValue)
                        .findFirst()
                        .orElse("Desconocido"))
                , creatorMap);

        var numberOfPitches = routeType == RouteType.SPORT
                ? 1
                : formUtils.askPositiveIntOrDefault("Número de largos: ", (route.getRoutePitches() != null ? route.getRoutePitches().size() : 0));

        var routePitches = showRoutePitchesForm(numberOfPitches, routeType);

        return new Route(routeId, name, routeType, difficulty, status, reopeningDate, sector.getId(), creatorId, routePitches);
    }

    private List<RoutePitch> showRoutePitchesForm(int quantity, RouteType routeType) {
        var anchors = getAnchorsForRoute(routeType);
        var rockTypes = List.of("Conglomerado", "Granito", "Caliza", "Arenisca", "Otros");
        var orientations = List.of(CardinalDirection.values());

        var minLength = routeType == RouteType.SPORT ? 5.0 : 15.0;
        var list = new ArrayList<RoutePitch>(quantity);

        for (var i = 0; i < quantity; i++) {
            formUtils.showMessage("Creación del largo " + (i + 1) + ":");

            var length = formUtils.askDoubleWithRange("Longitud del largo (m): ", minLength, 30.0);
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
                    0
            ));
        }
        return list;
    }

    private List<String> getAnchorsForRoute(RouteType routeType) {
        return switch (routeType) {
            case SPORT -> List.of("Spits", "Parabolts", "Químicos");
            case TRAD ->
                    List.of("Friends", "Tascones", "Bagas", "Pitones", "Tricams", "Big Bros", "Spits", "Parabolts", "Químicos");
            case ICE -> List.of("Friends", "Tascones", "Bagas", "Pitones", "Tricams", "Big Bros");
        };
    }
}
