package cat.sapalomera.escalada.view;

import cat.sapalomera.escalada.model.entity.Route;
import cat.sapalomera.escalada.model.entity.RouteLengthResult;
import cat.sapalomera.escalada.model.entity.School;
import cat.sapalomera.escalada.model.entity.Sector;
import cat.sapalomera.escalada.util.ConsoleTable;
import cat.sapalomera.escalada.view.form.SchoolForm;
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
                new MenuItem("show_data", "Mostrar datos de la escuela"),
                new MenuItem("manage_sectors", "Gestionar sectores"),
                new MenuItem("show_future_routes", "Ver próximas aperturas de vías"),
                new MenuItem("search_longest_routes", "Ver vías más largas"),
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
            formUtils.showMessage("No se han encontrado escuelas.");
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

    public void showDeletionImpact(List<Sector> sectors, List<Route> routes) {
        var writer = terminal.writer();
        formUtils.showMessage("[!] ATENCIÓN: Se van a eliminar los siguientes elementos asociados:");

        writer.println("\nSectores que se eliminarán:");
        for (var sector : sectors) {
            writer.printf("  - %s%n", sector.getName());
        }

        if (!routes.isEmpty()) {
            writer.println("\nVías que se eliminarán:");
            for (var route : routes) {
                writer.printf("  - %s%n", route.getName());
            }
        }
        writer.println();
        writer.flush();
    }

    public boolean askDeleteConfirmation(boolean hasDependencies) {
        var msg = "¿Estás seguro de querer eliminar esta escuela" + (hasDependencies ? " y TODO lo listado anteriormente?" : "?");
        return askDeleteConfirmation(msg);
    }

    public void listRouteLengthSearchResults(List<RouteLengthResult> results) {
        if (results.isEmpty()) {
            formUtils.showMessage("No se encontraron vías para esta escuela.");
            return;
        }

        var table = new ConsoleTable(terminal);
        var headers = new String[] { "Vía", "Longitud Total", "Sector" };

        table.printTable(
                headers,
                results,
                RouteLengthResult::getRouteName,
                r -> String.format("%.2f m", r.getTotalLength()),
                RouteLengthResult::getSectorName);
    }
}
