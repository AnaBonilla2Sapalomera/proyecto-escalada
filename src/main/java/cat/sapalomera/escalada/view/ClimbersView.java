package cat.sapalomera.escalada.view;

import cat.sapalomera.escalada.model.entity.Climber;
import cat.sapalomera.escalada.model.entity.Route;
import cat.sapalomera.escalada.util.ConsoleTable;
import cat.sapalomera.escalada.view.form.ClimberForm;
import org.jline.terminal.Terminal;

import java.util.List;
import java.util.Optional;

public class ClimbersView extends AbstractView {

    public ClimbersView(Terminal terminal) {
        super(terminal);
    }

    public String showSubMenu() {
        return showMenu("Gestión de escaladores:", List.of(
                new MenuItem("create", "Añadir nuevo escalador"),
                new MenuItem("select", "Gestionar un escalador"),
                new MenuItem("list", "Listar escaladores registrados"),
                new MenuItem("back", "Volver")));
    }

    public String showClimberSubMenu(Climber climber) {
        return showMenu("Opciones para " + climber.getNickname() + ":", List.of(
                new MenuItem("show_data", "Mostrar datos del escalador"),
                new MenuItem("set_max_route", "Establecer vía máxima"),
                new MenuItem("find_peers", "Ver escaladores con mismo nivel máximo"),
                new MenuItem("modify", "Modificar datos del escalador"),
                new MenuItem("delete", "Eliminar este escalador"),
                new MenuItem("back", "Volver")));
    }

    public Optional<Route> selectRoute(List<Route> routes) {
        return selectEntityFromList(
                routes,
                "Selecciona una vía:",
                "No hay vías disponibles.",
                r -> "%s (%s)".formatted(r.getName(), r.getDifficulty()),
                Route::getId);
    }

    public Climber showCreateClimberForm() {
        return new ClimberForm(formUtils).create();
    }

    public Climber showModifyClimberForm(Climber climber) {
        return new ClimberForm(formUtils).modify(climber);
    }

    public void listClimbers(List<Climber> climbers) {
        if (climbers.isEmpty()) {
            formUtils.showMessage("No se han encontrado escaladores.");
            return;
        }

        var table = new ConsoleTable(terminal);

        var headers = new String[] {
                "ID",
                "Nombre completo",
                "Nombre de usuario",
                "Fecha de nacimiento",
                "Estilo favorito",
                "Vía máxima ID"
        };

        table.printTable(
                headers,
                climbers,
                Climber::getId,
                Climber::getFullName,
                Climber::getNickname,
                Climber::getBirthDate,
                Climber::getPreferredStyle,
                Climber::getMaxRouteId);
    }

    public Optional<Climber> selectClimber(List<Climber> climbers) {
        return selectEntityFromList(
                climbers,
                "Selecciona un escalador:",
                "No hay escaladores para seleccionar.",
                Climber::getNickname,
                Climber::getId);
    }

    public void showRoutesWarning(List<Route> routes) {
        var writer = terminal.writer();
        writer.println("El escalador ha creado las siguientes vías, hay que eliminarlas antes de eliminarlo:");
        for (var route : routes) {
            writer.printf("- %s%n", route.getName());
        }
        writer.flush();
    }

    public boolean askDeleteConfirmation(boolean hasRoutes) {
        var msg = "Estás seguro de querer eliminar este escalador" + (hasRoutes ? " y sus vías creadas?" : "?");
        return askDeleteConfirmation(msg);
    }

    public void notMaxRouteDefined() {
        formUtils.showMessage("El escalador no ha superado ninguna vía.");
    }
}
