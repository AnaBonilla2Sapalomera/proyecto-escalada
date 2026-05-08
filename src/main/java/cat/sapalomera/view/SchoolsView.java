package cat.sapalomera.view;

import cat.sapalomera.model.entity.School;
import cat.sapalomera.model.enums.Popularity;
import cat.sapalomera.util.ConsoleTable;
import cat.sapalomera.util.FormUtils;
import org.jline.prompt.PrompterFactory;
import org.jline.terminal.Terminal;

import java.util.Collections;
import java.util.List;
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

    public String showSchoolSubMenu(School school) {
        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        builder.createListPrompt()
                .name("option").message("Opciones para " + school.getName() + ":")
                .newItem("manage_sectors").text("Gestionar Sectores").add()
                .newItem("show_future_routes").text("Mostrar vías disponibles en el futuro").add()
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
        var formUtils = new FormUtils(terminal);

        var name = formUtils.askStringRequired("Nombre de la escuela: ");

        var location = formUtils.askStringRequired("Localización de la escuela: ");
        var accessInstructions = formUtils.askStringRequired("Instrucciones de acceso: ");

        var rankPopularity = List.of(Popularity.HIGH, Popularity.MEDIUM, Popularity.LOW);
        var popularity = formUtils.askListOptions("Introduce la popularidad: ", rankPopularity);

        return new School(
                0,
                name,
                location,
                accessInstructions,
                popularity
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

    public boolean askDeleteConfirmation() {
        var formUtils = new FormUtils(terminal);
        var msg ="Estás seguro de querer eliminar esta escuela?";
        return formUtils.askYesNo(msg);
    }

    public void showFormCancelledMessage() {
        var formUtils = new FormUtils(terminal);
        formUtils.showMessage("Formulario cancelado.");
    }
}
