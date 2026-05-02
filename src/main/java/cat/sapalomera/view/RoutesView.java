package cat.sapalomera.view;

import cat.sapalomera.models.Route;
import cat.sapalomera.models.School;
import org.jline.prompt.PrompterFactory;
import org.jline.reader.LineReaderBuilder;
import org.jline.terminal.Terminal;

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

    public Route showCreateRouteForm() {
        var reader = LineReaderBuilder.builder().terminal(terminal).build();


        var name = FormUtils.askString(reader, "Nombre completo: ");

        var routeType = FormUtils.askOptions(terminal, "difficulty", "Tipus de ruta: ",
                Map.of("sport", "Deportiva", "trad", "Tradicional", "ice", "Hielo"));


        var difficulty = FormUtils.askOptions(terminal, "difficulty", "Dificultad de la ruta: ",
                Map.of("3", "Alta", "2", "Media", "1", "Baja"));

        var status = FormUtils.askOptions(terminal, "status", "Estado de la ruta: ",
                Map.of("suitable", "Apta", "construction", "Construccion", "closed", "Cerrada"));

        var reopeningDate = FormUtils.askDate(reader, "Fecha de abertura: ");

        // Se podria cambiar
        var sectorid = Long.parseLong(FormUtils.askString(reader, "Sector de la ruta: "));
        var creatorid = Long.parseLong(FormUtils.askString(reader, "Creador de la ruta: "));
        //


        return new Route(0, name, routeType, difficulty, status, reopeningDate, sectorid, creatorid);
    }

}
