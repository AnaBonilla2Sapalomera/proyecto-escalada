package cat.sapalomera.view;

import cat.sapalomera.models.Climber;

import cat.sapalomera.utils.FormUtils;
import cat.sapalomera.utils.ConsoleTable;
import org.jline.prompt.PrompterFactory;
import org.jline.reader.LineReaderBuilder;
import org.jline.terminal.Terminal;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ClimbersView {
    private final Terminal terminal;

    public ClimbersView(Terminal terminal) {
        this.terminal = terminal;
    }

    public String showSubMenu() {
        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        builder.createListPrompt()
                .name("option").message("Selecciona una opción:")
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

    public Climber showCreateClimberForm() {
        var reader = LineReaderBuilder.builder().terminal(terminal).build();

        var fullName = FormUtils.askStringRequired(reader, "Nombre completo: ");
        var nickname = FormUtils.askStringRequired(reader, "Nombre de usuario: ");
        var birthDate = FormUtils.askDate(reader, "Fecha de nacimiento (YYYY-MM-DD): ");

        var routeTypes = Map.of("sport", "Deportiva", "trad", "Clásica", "ice", "Hielo");
        var preferredStyle = FormUtils.askOptions(terminal, "Estilo favorito: ", routeTypes);

        return new Climber(0, fullName, nickname, birthDate, preferredStyle);
    }

    public void listClimbers(List<Climber> climbers) {
        if (climbers.isEmpty()) {
            terminal.writer().println("No hay escaladores registrados.");
            terminal.flush();
            return;
        }

        var table = new ConsoleTable(terminal);

        var headers = new String[]{
                "ID",
                "Nombre completo",
                "Nombre de usuario",
                "Fecha de nacimiento",
                "Estilo favorito",
        };

        table.printTable(
                headers,
                climbers,
                Climber::getId,
                Climber::getFullName,
                Climber::getNickname,
                Climber::getBirthDate,
                Climber::getPreferredStyle
        );
    }

    public Optional<Climber> selectClimber(List<Climber> climbers) {
        if (climbers.isEmpty()) {
            terminal.writer().println("Ningún escalador para seleccionar.");
            terminal.flush();
            return Optional.empty();
        }

        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        var listPrompt = builder.createListPrompt()
                .name("climber").message("Selecciona un escalador:");

        for (var climber : climbers) {
            listPrompt.newItem(String.valueOf(climber.getId())).text(climber.getNickname()).add();
        }
        listPrompt.addPrompt();

        try {
            var result = prompter.prompt(Collections.emptyList(), builder.build());
            var id = Long.parseLong(result.get("climber").getDisplayResult());
            return climbers.stream().filter(c -> c.getId() == id).findFirst();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
