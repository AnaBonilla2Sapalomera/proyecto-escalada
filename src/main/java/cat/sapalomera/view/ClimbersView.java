package cat.sapalomera.view;

import cat.sapalomera.models.Climber;

import org.jline.prompt.PrompterFactory;
import org.jline.reader.LineReaderBuilder;
import org.jline.terminal.Terminal;

import java.util.Collections;
import java.util.List;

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

    public Climber showCreateClimberForm() {
        var reader = LineReaderBuilder.builder().terminal(terminal).build();

        var fullName = FormUtils.askString(reader, "Nombre completo: ");
        var nickname = FormUtils.askString(reader, "Nombre de usuario: ");
        var birthDate = FormUtils.askDate(reader, "Fecha de nacimiento (YYYY-MM-DD): ");
        var preferredStyle = FormUtils.askString(reader, "Estilo favorito: ");

        return new Climber(0, fullName, nickname, birthDate, preferredStyle);
    }

    public void listClimbers(List<Climber> climbers) {
        if (climbers.isEmpty()) {
            terminal.writer().println("No hay escaladores registrados.");
            terminal.flush();
            return;
        }

        var table = new TableUtil(terminal);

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
}
