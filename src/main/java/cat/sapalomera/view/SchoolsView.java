package cat.sapalomera.view;

import cat.sapalomera.models.School;
import cat.sapalomera.utils.FormUtils;
import cat.sapalomera.utils.ConsoleTable;
import org.jline.prompt.PrompterFactory;
import org.jline.reader.LineReaderBuilder;
import org.jline.terminal.Terminal;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class SchoolsView {
    private final Terminal terminal;

    public SchoolsView(Terminal terminal) {
        this.terminal = terminal;
    }

    public String showSubMenu() {
        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        builder.createListPrompt()
                .name("option").message("Selecciona una opción:")
                .newItem("create").text("Crear").add()
                .newItem("select").text("Seleccionar escuela").add()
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

    public String showSchoolSubMenu() {
        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        builder.createListPrompt()
                .name("option").message("Selecciona una opción:")
                .newItem("manage_sectors").text("Gestionar Sectores").add()
                .newItem("show_future_routes").text("Mostrar vias disponibles en el futuro").add()
                .newItem("modify").text("Modificar").add()
                .newItem("delete").text("Eliminar").add()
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
        var reader = LineReaderBuilder.builder().terminal(terminal).build();

        var name = FormUtils.askStringRequired(reader, "Nombre de la escuela: ");

        var location = FormUtils.askStringRequired(reader, "Localizacion de la escuela: ");
        var accessInstructions = FormUtils.askStringRequired(reader, "Instrucciones de acceso: ");

        var rankPopularity = Map.of("3", "Alta", "2", "Media", "1", "Baja");
        var popularity = FormUtils.askOptions(terminal, "Introduce la popularidad: ", rankPopularity);

            return new School(
                    0,
                    name,
                    location,
                    accessInstructions,
                    Integer.parseUnsignedInt(popularity)
            );
    }


    public Optional<School> selectSchool(List<School> schools) {
        if (schools.isEmpty()) {
            terminal.writer().println("Ninguna escuela para seleccionar.");
            terminal.flush();
            return Optional.empty();
        }

        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        var listPrompt = builder.createListPrompt()
                .name("school").message("Selecciona una escuela:");

        for (var school : schools) {
            listPrompt.newItem(String.valueOf(school.getId())).text(school.getName()).add();
        }
        listPrompt.addPrompt();

        try {
            var result = prompter.prompt(Collections.emptyList(), builder.build());
            var id = Long.parseLong(result.get("school").getDisplayResult());
            return schools.stream().filter(s -> s.getId() == id).findFirst();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void listSchools(List<School> schools) {
        if (schools.isEmpty()) {
            terminal.writer().println("No hay escuelas registradas.");
            terminal.flush();
            return;
        }

        var table = new ConsoleTable(terminal);

        var headers = new String[]{
                "ID",
                "Nombre",
                "Localización",
                "Instrucciones de acceso",
                "Popularidad",
        };

        table.printTable(
                headers,
                schools,
                School::getId,
                School::getName,
                School::getLocation,
                School::getAccessInstructions,
                School::getPopularity
        );
    }
}
