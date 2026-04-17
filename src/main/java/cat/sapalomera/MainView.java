package cat.sapalomera;

import org.jline.prompt.PrompterFactory;
import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;

import java.io.IOException;
import java.util.ArrayList;

public class MainView {
    private final Terminal terminal;

    public MainView() throws IOException {
        terminal = TerminalBuilder.builder().system(true).build();
    }

    public void showMainMenu() {
        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        // Create an input prompt for text entry
        builder.createListPrompt()
                .name("option").message("Selecciona una opción:")
                .newItem("op1").text("Nueva Escalada").add()
                .newItem("op2").text("Ver Historial").add()
                .newItem("op3").text("Estadísticas").add()
                .newItem("op4").text("Salir").add()
                .addPrompt();

        try {
            var result = prompter.prompt(new ArrayList<>(), builder.build());
            var option = result.get("option").getDisplayResult();
            System.out.println("Selected option: " + option);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
