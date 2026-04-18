package cat.sapalomera.view;

import org.jline.prompt.PrompterFactory;
import org.jline.terminal.Terminal;

import java.util.ArrayList;

public class MenuView {
    private final Terminal terminal;

    public MenuView(Terminal terminal) {
        this.terminal = terminal;
    }

    public String showMainMenu() {
        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        builder.createListPrompt()
                .name("option").message("Selecciona una opción:")
                .newItem("manage_schools").text("Gestión de escuelas").add()
                .newItem("manage_sectors").text("Gestión de sectores").add()
                .newItem("manage_routes").text("Gestión de vías").add()
                .newItem("manage_climbers").text("Gestión de escaladores").add()
                .newItem("exit").text("Salir").add()
                .addPrompt();

        try {
            var result = prompter.prompt(new ArrayList<>(), builder.build());
            return result.get("option").getDisplayResult();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
