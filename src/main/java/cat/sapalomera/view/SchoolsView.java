package cat.sapalomera.view;

import cat.sapalomera.model.entity.Route;
import cat.sapalomera.model.entity.School;
import cat.sapalomera.model.entity.Sector;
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
                new MenuItem("back", "Volver")
        ));
    }

    public String showSchoolSubMenu(School school) {
        return showMenu("Opciones para " + school.getName() + ":", List.of(
                new MenuItem("manage_sectors", "Gestionar sectores"),
                new MenuItem("show_future_routes", "Ver próximas aperturas de vías"),
                new MenuItem("modify", "Modificar datos de la escuela"),
                new MenuItem("delete", "Eliminar esta escuela"),
                new MenuItem("back", "Volver")
        ));
    }

    public School showCreateSchoolForm() {
        return new SchoolForm(formUtils).show();
    }

    public Optional<School> selectSchool(List<School> schools) {
        return selectEntityFromList(
                schools,
                "Selecciona una escuela:",
                "Ninguna escuela para seleccionar.",
                School::getName,
                School::getId
        );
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

    public void showSectorRouteWarning(List<Sector> sectors, List<Route> routes) {
        var writer = terminal.writer();
        writer.println("La escuela esta asociada a los siguientes rutas y sectores, hay que eliminarlos antes de eliminarla:");
        writer.println("Sectores: ");
        for (var sector : sectors) {
            writer.printf("- %s%n", sector.getName());
        }

        writer.println("Rutas: ");
        for (var route : routes) {
            writer.printf("- %s%n", route.getName());
        }
        writer.flush();
    }
    public void showSectorWarning(List<Sector> sectors) {
        var writer = terminal.writer();
        writer.println("La escuela esta asociada a los siguientes sectores, hay que eliminarlos antes de eliminarla:");
        for (var sector : sectors) {
            writer.printf("- %s%n", sector.getName());
        }
        writer.flush();

    }

    public void showRouteWarning(List<Route> routes) {
        var writer = terminal.writer();
        writer.println("La escuela esta asociada a los siguientes sectores, hay que eliminarlos antes de eliminarla:");
        for (var route : routes) {
            writer.printf("- %s%n", route.getName());
        }
        writer.flush();

    }


    public boolean askDeleteConfirmation(boolean hasSectors) {
        var msg = "Estás seguro de querer eliminar esta escuela" + (hasSectors ? " y sus sectores relacioandos?" : "?");
        return askDeleteConfirmation(msg);
    }
}
