package cat.sapalomera.view;

import cat.sapalomera.model.entity.Climber;
import cat.sapalomera.model.entity.Route;
import cat.sapalomera.model.entity.Sector;
import cat.sapalomera.util.ConsoleTable;
import cat.sapalomera.view.form.RouteForm;
import org.jline.terminal.Terminal;

import java.util.List;
import java.util.Optional;

public class RoutesView extends AbstractView {

    public RoutesView(Terminal terminal) {
        super(terminal);
    }

    public String showSubMenu(Sector sector) {
        return showMenu("Vías de " + sector.getName() + ". Selecciona una opción:", List.of(
                new MenuItem("create", "Crear"),
                new MenuItem("select", "Seleccionar vía"),
                new MenuItem("list", "Listar"),
                new MenuItem("back", "Volver")
        ));
    }

    public String showRouteSubMenu(Route route) {
        return showMenu("Opciones para " + route.getName() + ". Selecciona una opción:", List.of(
                new MenuItem("modify", "Modificar"),
                new MenuItem("delete", "Eliminar"),
                new MenuItem("back", "Volver")
        ));
    }

    public Optional<Route> selectRoute(List<Route> routes) {
        return selectEntityFromList(
                routes,
                "Selecciona una vía:",
                "Ninguna vía para seleccionar.",
                Route::getName,
                Route::getId
        );
    }

    public void noClimbersRegisteredToSetCreator() {
        formUtils.showMessage("No hay escaladores registrados. "
                + "Debería crearlos para poder establecerse el creador de la vía.");
    }

    public Route showCreateRouteForm(Sector sector, List<Climber> climbers) {
        return new RouteForm(formUtils).create(sector, climbers);
    }

    public Route showModifyRouteForm(Sector sector, Route route, List<Climber> climbers) {
        return new RouteForm(formUtils).modify(sector, route, climbers);
    }

    public void listRoutes(List<Route> routes) {
        if (routes.isEmpty()) {
            terminal.writer().println("No hay vías registradas.");
            terminal.flush();
            return;
        }

        var table = new ConsoleTable(terminal);

        var headers = new String[]{
                "ID",
                "Nombre",
                "Tipo de ruta",
                "Dificultad",
                "Estado",
                "Fecha de reapertura",
                "ID del creador"
        };

        table.printTable(
                headers,
                routes,
                Route::getId,
                Route::getName,
                Route::getRouteType,
                Route::getDifficulty,
                Route::getStatus,
                Route::getReopeningDate,
                Route::getCreatorId
        );
    }

    public boolean askDeleteConfirmation() {
        return askDeleteConfirmation("Estás seguro de querer eliminar esta vía?");
    }
}
