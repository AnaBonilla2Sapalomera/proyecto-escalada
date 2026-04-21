package cat.sapalomera.view;

import cat.sapalomera.models.School;
import org.jline.prompt.PrompterFactory;
import org.jline.terminal.Terminal;

import java.util.ArrayList;
import java.util.Collections;

public class MenuSchoolsView {
    private final Terminal terminal;

    public MenuSchoolsView(Terminal terminal) {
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

    public School showCreateSchoolForm() {
        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        builder.createInputPrompt()
                .name("name").message("Introduce el nombre de la escuela: ")
                .addPrompt();

        builder.createInputPrompt()
                .name("location").message("Introduce la localizacion de la escuela: ")
                .addPrompt();

        builder.createInputPrompt()
                .name("access_instructions").message("Introduce instrucciones de acceso: ")
                .addPrompt();

        builder.createListPrompt()
                .name("popularity").message("Introduce el tipo de escuela: ")
                .add("3", "Alto")
                .add("2", "Medio")
                .add("1", "Bajo")
                .addPrompt();

        try {
            var result = prompter.prompt(new ArrayList<>(), builder.build());
            return new School(
                    0,
                    result.get("name").getResult(),
                    result.get("location").getResult(),
                    result.get("access_instructions").getResult(),
                    Integer.parseUnsignedInt(result.get("popularity").getResult())
            );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
