package cat.sapalomera.view;

import cat.sapalomera.models.Route;
import org.jline.prompt.PrompterFactory;
import org.jline.reader.LineReaderBuilder;
import org.jline.terminal.Terminal;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Map;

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

    public Route showCreateRouteForm(long sectorId) {
        var reader = LineReaderBuilder.builder().terminal(terminal).build();

        var name = FormUtils.askString(reader, "Nombre de la vía: ");

        var routeTypes = Map.of("sport", "Deportiva", "trad", "Tradicional", "ice", "Hielo");
        var routeType = FormUtils.askOptions(terminal, "Tipo de vía: ", routeTypes);

        var difficultyTypes = Map.of("3", "Alta", "2", "Media", "1", "Baja");
        var difficulty = FormUtils.askOptions(terminal, "Dificultad: ", difficultyTypes);

        var statusTypes = Map.of("suitable", "Apta", "construction", "Construccion", "closed", "Cerrada");
        var status = FormUtils.askOptions(terminal, "Estado: ", statusTypes);

        // todo: cambiar a optional
        LocalDate reopeningDate = null;
        if (!status.equals("suitable")) {
            reopeningDate = FormUtils.askDate(reader, "Fecha de reabertura: ");
        }

        // todo: no habría que pedir el id directamente
        var creatorid = FormUtils.askInteger(reader, "Creador: ");

        return new Route(0, name, routeType, difficulty, status, reopeningDate, sectorId, creatorid);
    }
}
