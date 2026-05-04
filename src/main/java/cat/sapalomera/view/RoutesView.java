package cat.sapalomera.view;

import cat.sapalomera.models.Climber;
import cat.sapalomera.models.Route;
import org.jline.prompt.PrompterFactory;
import org.jline.reader.LineReaderBuilder;
import org.jline.terminal.Terminal;

import java.time.LocalDate;
import java.util.*;

public class RoutesView {
    private final Terminal terminal;

    public RoutesView(Terminal terminal) {
        this.terminal = terminal;
    }

    public String showSubMenu(String sectorName) {

        if (sectorName.trim().isBlank()) {
            return "back";
        }

        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        builder.createListPrompt()
                .name("option").message("Vías de " + sectorName + ". \nSelecciona una opción:")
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

    public Optional<Route> showCreateRouteForm(long sectorId, List<Climber> climbers) {
        var reader = LineReaderBuilder.builder().terminal(terminal).build();

        var name = FormUtils.askString(reader, "Nombre de la vía: ");

        var routeTypes = Map.of("sport", "Deportiva", "trad", "Tradicional", "ice", "Hielo");
        var routeType = FormUtils.askOptions(terminal, "Tipo de vía: ", routeTypes);

        var difficultyTypes = Map.of("3", "Alta", "2", "Media", "1", "Baja");
        var difficulty = FormUtils.askOptions(terminal, "Dificultad: ", difficultyTypes);

        var statusTypes = Map.of("suitable", "Apta", "construction", "Construccion", "closed", "Cerrada");
        var status = FormUtils.askOptions(terminal, "Estado: ", statusTypes);

        var reopeningDate = Optional.of(status)
                .filter(s -> !s.equals("suitable"))
                .map(s -> FormUtils.askDate(reader, "Fecha de reabertura: "));

        var creator = FormUtils.askString(reader, "Nombre de usuario del creador: ");

        var creatorid = climbers.stream()
                .filter(c -> Objects.equals(c.getNickname(), creator))
                .findFirst()
                .map(Climber::getId)
                .orElse(0L);

        if (creatorid == 0L) {
            return Optional.empty();
        }


        return Optional.of(
                new Route(0, name, routeType, difficulty, status, reopeningDate, sectorId, creatorid)
        );
    }
}
