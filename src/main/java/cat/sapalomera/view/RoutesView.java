package cat.sapalomera.view;

import cat.sapalomera.model.entity.Climber;
import cat.sapalomera.model.entity.Route;
import cat.sapalomera.model.entity.RoutePitch;
import cat.sapalomera.model.entity.Sector;
import cat.sapalomera.model.enums.CardinalDirection;
import cat.sapalomera.model.enums.RouteStatus;
import cat.sapalomera.model.enums.RouteType;
import cat.sapalomera.model.enums.TerrainType;
import cat.sapalomera.util.ConsoleTable;
import cat.sapalomera.util.FormUtils;
import cat.sapalomera.util.RouteDifficultyInputValidator;
import org.jline.prompt.PrompterFactory;
import org.jline.terminal.Terminal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class RoutesView {
    private final Terminal terminal;

    public RoutesView(Terminal terminal) {
        this.terminal = terminal;
    }

    public String showSubMenu(Sector sector) {
        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        builder.createListPrompt()
                .name("option").message("Vías de " + sector.getName() + ". Selecciona una opción:")
                .newItem("create").text("Crear").add()
                .newItem("select").text("Seleccionar vía").add()
                .newItem("list").text("Listar").add()
                .newItem("back").text("Volver").add()
                .addPrompt();

        try {
            var result = prompter.prompt(Collections.emptyList(), builder.build());
            return result.get("option").getDisplayResult();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public String showRouteSubMenu(Route route) {
        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        builder.createListPrompt()
                .name("option").message("Opciones para " + route.getName() + ". Selecciona una opción:")
                .newItem("modify").text("Modificar").add()
                .newItem("delete").text("Eliminar").add()
                .newItem("back").text("Volver").add()
                .addPrompt();

        try {
            var result = prompter.prompt(Collections.emptyList(), builder.build());
            return result.get("option").getDisplayResult();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Optional<Route> selectRoute(List<Route> routes) {
        if (routes.isEmpty()) {
            terminal.writer().println("Ninguna vía para seleccionar.");
            terminal.flush();
            return Optional.empty();
        }

        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        var listPrompt = builder.createListPrompt()
                .name("route").message("Selecciona una vía:");

        for (var route : routes) {
            listPrompt.newItem(String.valueOf(route.getId())).text(route.getName()).add();
        }

        listPrompt.addPrompt();

        try {
            var result = prompter.prompt(Collections.emptyList(), builder.build());
            var id = Long.parseLong(result.get("route").getDisplayResult());
            return routes.stream().filter(r -> r.getId() == id).findFirst();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void noClimbersRegisteredToSetCreator() {
        var formUtils = new FormUtils(terminal);
        formUtils.showMessage("No hay escaladores registrados. "
                + "Debería crearlos para poder establecerse el creador de la vía.");
    }

    public Route showCreateRouteForm(Sector sector, List<Climber> climbers) {
        var formUtils = new FormUtils(terminal);

        var name = formUtils.askStringRequired("Nombre de la vía: ");

        // ya que los sectores de hielo solo pueden ser de hielo, solo se preguntará cuando pueda ser deportiva o clásica
        var routeTypes = List.of(RouteType.SPORT, RouteType.TRAD);
        var routeType = sector.getTerrainType() == TerrainType.ROCK
                ? formUtils.askListOptions("Tipo de vía: ", routeTypes)
                : RouteType.ICE;

        var difficultyValidator = new RouteDifficultyInputValidator(routeType);
        var difficulty = formUtils.askWithValidator(difficultyValidator, "Dificultad: ");

        var statusTypes = List.of(RouteStatus.SUITABLE, RouteStatus.CONSTRUCTION, RouteStatus.ENCLOSED);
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

    private List<String> getAnchorsForRoute(RouteType routeType) {
        return switch (routeType) {
            case SPORT -> List.of("Spits", "Parabolts", "Químicos");
            case TRAD ->
                    List.of("Friends", "Tascones", "Bagas", "Pitones", "Tricams", "Big Bros", "Spits", "Parabolts", "Químicos");
            case ICE -> List.of("Friends", "Tascones", "Bagas", "Pitones", "Tricams", "Big Bros");
        };
    }

    private List<RoutePitch> showRoutePitchesForm(int quantity, RouteType routeType) {
        var formUtils = new FormUtils(terminal);

        var anchors = getAnchorsForRoute(routeType);
        var rockTypes = List.of("Conglomerado", "Granito", "Caliza", "Arenisca", "Otros");
        var orientations = List.of(
                CardinalDirection.NORTH,
                CardinalDirection.SOUTH,
                CardinalDirection.EAST,
                CardinalDirection.WEST,
                CardinalDirection.NORTHEAST,
                CardinalDirection.NORTHWEST,
                CardinalDirection.SOUTHEAST,
                CardinalDirection.SOUTHWEST
        );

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
                    0
            ));
        }

        return list;
    }

    public void listRoutes(List<Route> routes) {
        if (routes.isEmpty()) {
            terminal.writer().println("No hay vías registradas.");
            terminal.flush();
            return;
        }

        var table = new ConsoleTable(terminal);

        var headers = new String[]{
                "ID",
                "Nombre",
                "Tipo de ruta",
                "Dificultad",
                "Estado",
                "Fecha de reapertura",
                "ID del creador"
        };

        table.printTable(
                headers,
                routes,
                Route::getId,
                Route::getName,
                Route::getRouteType,
                Route::getDifficulty,
                Route::getStatus,
                Route::getReopeningDate,
                Route::getCreatorId
        );
    }

    public boolean askDeleteConfirmation() {
        var formUtils = new FormUtils(terminal);
        var msg = "Estás seguro de querer eliminar esta vía?";
        return formUtils.askYesNo(msg);
    }

    public void showFormCancelledMessage() {
        var formUtils = new FormUtils(terminal);
        formUtils.showMessage("Formulario cancelado.");
    }
}
