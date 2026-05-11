package cat.sapalomera.view;

import cat.sapalomera.model.entity.Climber;
import cat.sapalomera.model.entity.Restriction;
import cat.sapalomera.model.entity.Route;
import cat.sapalomera.model.entity.Sector;
import cat.sapalomera.util.ConsoleTable;
import cat.sapalomera.view.form.RestrictionForm;
import cat.sapalomera.view.form.RouteForm;
import org.jline.terminal.Terminal;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RoutesView extends AbstractView {

    public RoutesView(Terminal terminal) {
        super(terminal);
    }

    public String showSubMenu(Sector sector) {
        return showMenu("Vías de " + sector.getName() + ":", List.of(
                new MenuItem("create", "Añadir nueva vía"),
                new MenuItem("select", "Gestionar una vía"),
                new MenuItem("list", "Listar vías registradas"),
                new MenuItem("back", "Volver")));
    }

    public String showRouteSubMenu(Route route) {
        return showMenu("Opciones para " + route.getName() + ":", List.of(
                new MenuItem("view_restrictions", "Ver restricciones vigentes"),
                new MenuItem("add_restriction", "Añadir restricción temporal"),
                new MenuItem("delete_restriction", "Eliminar restricción"),
                new MenuItem("modify", "Modificar datos de la vía"),
                new MenuItem("delete", "Eliminar esta vía"),
                new MenuItem("back", "Volver")));
    }

    public Optional<Restriction> selectRestriction(List<Restriction> restrictions) {
        return selectEntityFromList(
                restrictions,
                "Selecciona una restricción:",
                "No hay restricciones para seleccionar.",
                Restriction::getDescription,
                Restriction::getId);
    }

    public void listRestrictions(List<Restriction> routeRestrictions,
            List<Restriction> sectorRestrictions) {
        if (routeRestrictions.isEmpty() && sectorRestrictions.isEmpty()) {
            terminal.writer().println("No hay restricciones registradas para esta vía ni para su sector.");
            terminal.flush();
            return;
        }

        var table = new ConsoleTable(terminal);
        var headers = new String[] {
                "Dónde",
                "ID",
                "Descripción",
                "Fecha inicio",
                "Fecha fin"
        };

        var allRows = new ArrayList<RestrictionRow>();

        for (var r : sectorRestrictions) {
            allRows.add(new RestrictionRow("Sector", r));
        }
        for (var r : routeRestrictions) {
            allRows.add(new RestrictionRow("Vía", r));
        }

        table.printTable(
                headers,
                allRows,
                RestrictionRow::type,
                r -> r.restriction().getId(),
                r -> r.restriction().getDescription(),
                r -> r.restriction().getStartDate(),
                r -> r.restriction().getEndDate());
    }

    public Optional<Route> selectRoute(List<Route> routes) {
        return selectEntityFromList(
                routes,
                "Selecciona una vía:",
                "Ninguna vía para seleccionar.",
                Route::getName,
                Route::getId);
    }

    public void noClimbersRegisteredToSetCreator() {
        formUtils.showMessage("No hay escaladores registrados. "
                + "Debería crearlos para poder establecerse el creador de la vía.");
    }

    public Route showCreateRouteForm(Sector sector, List<Climber> climbers) {
        return new RouteForm(formUtils).show(sector, climbers);
    }

    public Restriction showCreateRestrictionForm(Route route) {
        return new RestrictionForm(formUtils).show(null, route.getId());
    }

    public void listRoutes(List<Route> routes) {
        if (routes.isEmpty()) {
            terminal.writer().println("No hay vías registradas.");
            terminal.flush();
            return;
        }

        var table = new ConsoleTable(terminal);

        var headers = new String[] {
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
                Route::getCreatorId);
    }

    public boolean askDeleteConfirmation() {
        return askDeleteConfirmation("Estás seguro de querer eliminar esta vía?");
    }

    public boolean askDeleteRestrictionConfirmation() {
        return askDeleteConfirmation("¿Estás seguro de querer eliminar esta restricción?");
    }

    private record RestrictionRow(String type, Restriction restriction) {
    }

    public Optional<Route> selectRoute(List<Route> routes) {
        if (routes.isEmpty()) {
            terminal.writer().println("Ninguna vía para seleccionar.");
            terminal.flush();
            return Optional.empty();
        }

        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        var listPrompt = builder.createListPrompt()
                .name("route").message("Selecciona una vía:");

        for (var route : routes) {
            listPrompt.newItem(String.valueOf(route.getId())).text(route.getName()).add();
        }
        listPrompt.addPrompt();

        try {
            var result = prompter.prompt(Collections.emptyList(), builder.build());
            var id = Long.parseLong(result.get("route").getDisplayResult());
            return routes.stream().filter(r -> r.getId() == id).findFirst();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
