package cat.sapalomera.view;

import cat.sapalomera.models.Climber;
import cat.sapalomera.models.Route;
import cat.sapalomera.models.RoutePitch;
import cat.sapalomera.models.Sector;
import cat.sapalomera.utils.FormUtils;
import cat.sapalomera.utils.RegexInputValidator;
import cat.sapalomera.utils.ConsoleTable;
import org.jline.prompt.PrompterFactory;
import org.jline.reader.LineReaderBuilder;
import org.jline.terminal.Terminal;

import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class RoutesView {
    private final Terminal terminal;

    public RoutesView(Terminal terminal) {
        this.terminal = terminal;
    }

    public String showSubMenu(String sectorName) {
        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        builder.createListPrompt()
                .name("option").message("Vías de " + sectorName + ". Selecciona una opción:")
                .newItem("create").text("Crear").add()
                .newItem("modify").text("Modificar").add()
                .newItem("delete").text("Eliminar").add()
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

    public Route showCreateRouteForm(Sector sector, List<Climber> climbers) {
        var reader = LineReaderBuilder.builder().terminal(terminal).build();

        var name = FormUtils.askStringRequired(reader, "Nombre de la vía: ");

        // ya que los sectores de hielo solo pueden ser de hielo, solo se preguntará cuando pueda ser deportiva o clásica
        var routeTypes = Map.of("sport", "Deportiva", "trad", "Clásica");
        var routeType = sector.getTerrainType().equals("rock")
                ? FormUtils.askOptions(terminal, "Tipo de vía: ", routeTypes)
                : "ice";

        var difficultyValidator = new RegexInputValidator(
                Pattern.compile("^\\d[abc]?\\+?$"),
                "La dificultad no coincide con un formato valido (ej. 5c+, 6a, 6a+, 6b, 6b+)."
        );
        var difficulty = FormUtils.askWithValidator(reader, difficultyValidator, "Dificultad: ");

        var statusTypes = Map.of("suitable", "Apta", "construction", "Construccion", "closed", "Cerrada");
        var status = FormUtils.askOptions(terminal, "Estado: ", statusTypes);

        var reopeningDate = Optional.of(status)
                .filter(s -> !s.equals("suitable"))
                .map(s -> FormUtils.askDate(reader, "Fecha de reabertura: "));

        var creatorMap = climbers.stream().collect(Collectors.toMap(
                c -> String.valueOf(c.getId()),
                Climber::getNickname
        ));
        var creatorId = Long.parseUnsignedLong(FormUtils.askOptions(terminal, "Creador: ", creatorMap));

        var numberOfPitches = routeType.equals("sport")
                ? 1
                : FormUtils.askUnsignedInt(reader, "Número de vías: ", 1);

        var routePitches = showRoutePitchesForm(numberOfPitches, routeType);

        return new Route(0, name, routeType, difficulty, status, reopeningDate, sector.getId(), creatorId, routePitches);
    }

    private List<String> getAnchorsForRoute(String routeType) {
        return switch (routeType) {
            case "sport" -> List.of("Spits", "Parabolts", "Químicos");
            case "trad" ->
                    List.of("Friends", "Tascones", "Bagas", "Pitones", "Tricams", "Big Bros", "Spits", "Parabolts", "Químicos");
            case "ice" -> List.of("Friends", "Tascones", "Bagas", "Pitones", "Tricams", "Big Bros");
            default -> throw new IllegalStateException("Unexpected value: " + routeType);
        };
    }

    private List<RoutePitch> showRoutePitchesForm(int quantity, String routeType) {
        var reader = LineReaderBuilder.builder().terminal(terminal).build();

        var anchors = getAnchorsForRoute(routeType);
        var rockTypes = List.of("Conglomerado", "Granito", "Caliza", "Arenisca", "Otros");
        var orientations = Map.of(
                "N", "Norte",
                "NE", "Noreste",
                "NO", "Noroeste",
                "SE", "Sureste",
                "SO", "Suroeste",
                "E", "Este",
                "O", "Oeste",
                "S", "Sur"
        );

        var list = new ArrayList<RoutePitch>(quantity);

        for (var i = 0; i < quantity; i++) {
            FormUtils.showMessage(terminal, "Creación del largo " + (i + 1) + ":");

            var length = FormUtils.askDouble(reader, "Longitud del largo (Km): ");
            var orientation = FormUtils.askOptions(terminal, "Selecciona la orientación: ", orientations);
            var anchor = FormUtils.askListOptions(terminal, "Selecciona el anclaje: ", anchors);
            var rockType = FormUtils.askListOptions(terminal, "Selecciona tipo de roca: ", rockTypes);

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
            terminal.writer().println("No hay vias registradas.");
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
                "Fecha de reabertura",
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
}
