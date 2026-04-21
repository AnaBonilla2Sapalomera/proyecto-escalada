package cat.sapalomera.view;

import org.jline.prompt.PrompterFactory;
import org.jline.terminal.Terminal;

import java.util.ArrayList;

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
            var result = prompter.prompt(new ArrayList<>(), builder.build());
            return result.get("option").getDisplayResult();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
