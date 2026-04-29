package cat.sapalomera.view;

import cat.sapalomera.models.Sector;
import org.jline.prompt.PrompterFactory;
import org.jline.terminal.Terminal;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class SectorsView {
    private final Terminal terminal;

    public SectorsView(Terminal terminal) {
        this.terminal = terminal;
    }

    public String showSubMenu(String schoolName) {
        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        builder.createListPrompt()
                .name("option").message("Sectores de " + schoolName + ". Selecciona una opción:")
                .newItem("create").text("Crear").add()
                .newItem("manage_routes").text("Gestionar Vías").add()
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

    public Optional<Sector> selectSector(List<Sector> sectors) {
        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        var listPrompt = builder.createListPrompt()
                .name("sector").message("Selecciona un sector:");

        for (var sector : sectors) {
            listPrompt.newItem(String.valueOf(sector.getId())).text(sector.getName()).add();
        }
        listPrompt.addPrompt();

        try {
            var result = prompter.prompt(Collections.emptyList(), builder.build());
            var id = Long.parseLong(result.get("sector").getDisplayResult());
            return sectors.stream().filter(s -> s.getId() == id).findFirst();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void listSectors(List<Sector> sectors) {
        for (var sector : sectors) {
            terminal.writer().println(sector);
        }
        terminal.flush();
    }
}
