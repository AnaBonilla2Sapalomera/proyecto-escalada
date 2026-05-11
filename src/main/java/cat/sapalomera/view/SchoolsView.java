package cat.sapalomera.view;

import cat.sapalomera.model.entity.School;
import cat.sapalomera.util.ConsoleTable;
import cat.sapalomera.view.form.SchoolForm;
import org.jline.terminal.Terminal;

import java.util.List;
import java.util.Optional;

public class SchoolsView extends AbstractView {

    public SchoolsView(Terminal terminal) {
        super(terminal);
    }

    public String showSubMenu() {
        return showMenu("Gestión de escuelas:", List.of(
                new MenuItem("create", "Añadir nueva escuela"),
                new MenuItem("select", "Gestionar una escuela"),
                new MenuItem("list", "Listar escuelas registradas"),
                new MenuItem("back", "Volver")));
    }

    public String showSchoolSubMenu(School school) {
        return showMenu("Opciones para " + school.getName() + ":", List.of(
                new MenuItem("manage_sectors", "Gestionar sectores"),
                new MenuItem("show_future_routes", "Ver próximas aperturas de vías"),
                new MenuItem("modify", "Modificar datos de la escuela"),
                new MenuItem("delete", "Eliminar esta escuela"),
                new MenuItem("back", "Volver")));
    }

    public School showCreateSchoolForm() {
        return new SchoolForm(formUtils).create();
    }

    public School showModifySchoolForm(School school){
        return new SchoolForm(formUtils).modify(school);
    }

    public Optional<School> selectSchool(List<School> schools) {
        return selectEntityFromList(
                schools,
                "Selecciona una escuela:",
                "Ninguna escuela para seleccionar.",
                School::getName,
                School::getId);
    }

    public void listSchools(List<School> schools) {
        if (schools.isEmpty()) {
            terminal.writer().println("No hay escuelas registradas.");
            terminal.flush();
            return;
        }

        var table = new ConsoleTable(terminal);

        var headers = new String[] {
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
                School::getPopularity);
    }

    public boolean askDeleteConfirmation() {
        return askDeleteConfirmation("Estás seguro de querer eliminar esta escuela?");
    }
}
