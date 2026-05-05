package cat.sapalomera.view;

import cat.sapalomera.models.Climber;
import cat.sapalomera.models.Route;
import cat.sapalomera.models.RouteSection;
import cat.sapalomera.models.Sector;
import org.jline.prompt.PrompterFactory;
import org.jline.reader.LineReaderBuilder;
import org.jline.terminal.Terminal;

import java.util.*;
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
                .newItem("search").text("Buscar").add()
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

        var difficultyTypes = Map.of("3", "Alta", "2", "Media", "1", "Baja");
        var difficulty = FormUtils.askOptions(terminal, "Dificultad: ", difficultyTypes);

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

        var numberOfSections = routeType.equals("sport")
                ? 1
                : FormUtils.askUnsignedInt(reader, "Número de vías: ");

        var routeSections = showRouteSectionForm(numberOfSections, routeType);

        return new Route(0, name, routeType, difficulty, status, reopeningDate, sector.getId(), creatorId, routeSections);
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

    private List<RouteSection> showRouteSectionForm(int quantity, String routeType) {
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

        var list = new ArrayList<RouteSection>(quantity);

        for (var i = 0; i < quantity; i++) {
            FormUtils.showMessage(terminal, "Creación de la sección " + (i + 1) + ":");

            var length = FormUtils.askDouble(reader, "Largo de la sección (Km): ");
            var orientation = FormUtils.askOptions(terminal, "Selecciona la orientación: ", orientations);
            var anchor = FormUtils.askListOptions(terminal, "Selecciona el anclaje: ", anchors);
            var rockType = FormUtils.askListOptions(terminal, "Selecciona tipo de roca: ", rockTypes);

            list.add(new RouteSection(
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

        var table = new TableUtil(terminal);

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
}
