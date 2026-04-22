package cat.sapalomera.view;

import cat.sapalomera.models.Climber;
import org.jline.prompt.PrompterFactory;
import org.jline.terminal.Terminal;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Collections;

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
        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        builder.createInputPrompt()
                .name("fullName").message("Introduce el nombre del escalador: ")
                .addPrompt();

        builder.createInputPrompt()
                .name("nickname").message("Introduce el nombre de usuario del escalador: ")
                .addPrompt();

        builder.createInputPrompt()
                .name("birthDate").message("Introduce la fecha de nacimiento del escalador: ")
                .validator(input -> {
                    try {
                        LocalDate.parse(input);
                        return true;
                    } catch (DateTimeParseException e) {
                        return false;
                    }
                })
                .addPrompt();

        builder.createInputPrompt()
                .name("preferredStyle").message("Introduce el estilo favorito del escalador: ")
                .addPrompt();

        try {
            var result = prompter.prompt(Collections.emptyList(), builder.build());
            return new Climber(
                    0,
                    result.get("fullName").getResult(),
                    result.get("nickname").getResult(),
                    LocalDate.parse(result.get("birthDate").getResult()),
                    result.get("preferredStyle").getResult()
            );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
