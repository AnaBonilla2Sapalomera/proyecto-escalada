package cat.sapalomera.view;

import cat.sapalomera.model.entity.Restriction;
import cat.sapalomera.model.entity.Route;
import cat.sapalomera.model.entity.School;
import cat.sapalomera.model.entity.Sector;
import cat.sapalomera.util.ConsoleTable;
import cat.sapalomera.view.form.RestrictionForm;
import cat.sapalomera.view.form.SectorForm;
import org.jline.terminal.Terminal;

import java.util.List;
import java.util.Optional;

public class SectorsView extends AbstractView {

    public SectorsView(Terminal terminal) {
        super(terminal);
    }

    public String showSubMenu(School school) {
        return showMenu("Sectores de " + school.getName() + ":", List.of(
                new MenuItem("create", "Añadir nuevo sector"),
                new MenuItem("select", "Gestionar un sector"),
                new MenuItem("list", "Listar sectores registrados"),
                new MenuItem("back", "Volver")));
    }

    public String showSectorSubMenu(Sector sector) {
        return showMenu("Opciones para " + sector.getName() + ":", List.of(
                new MenuItem("show_data", "Mostrar datos del sector"),
                new MenuItem("manage_routes", "Gestionar vías"),
                new MenuItem("view_restrictions", "Ver restricciones vigentes"),
                new MenuItem("add_restriction", "Añadir restricción temporal"),
                new MenuItem("delete_restriction", "Eliminar restricción"),
                new MenuItem("modify", "Modificar datos del sector"),
                new MenuItem("delete", "Eliminar este sector"),
                new MenuItem("back", "Volver")));
    }

    public Optional<cat.sapalomera.model.entity.Restriction> selectRestriction(
            List<cat.sapalomera.model.entity.Restriction> restrictions) {
        return selectEntityFromList(
                restrictions,
                "Selecciona una restricción:",
                "No hay restricciones para seleccionar.",
                cat.sapalomera.model.entity.Restriction::getDescription,
                cat.sapalomera.model.entity.Restriction::getId);
    }

    public void listRestrictions(List<Restriction> restrictions) {
        if (restrictions.isEmpty()) {
            formUtils.showMessage("No se han encontrado restricciones para este sector.");
            return;
        }

        var table = new ConsoleTable(terminal);

        var headers = new String[] {
                "ID",
                "Descripción",
                "Fecha inicio",
                "Fecha fin"
        };

        table.printTable(
                headers,
                restrictions,
                Restriction::getId,
                Restriction::getDescription,
                Restriction::getStartDate,
                Restriction::getEndDate);
    }

    public Optional<Sector> selectSector(List<Sector> sectors) {
        return selectEntityFromList(
                sectors,
                "Selecciona un sector:",
                "Ningún sector para seleccionar.",
                Sector::getName,
                Sector::getId);
    }

    public Sector showCreateSectorForm(long schoolId) {
        return new SectorForm(formUtils).create(schoolId);
    }

    public Sector showModifySectorForm(long schoolId, Sector sector) {
        return new SectorForm(formUtils).modify(schoolId, sector);
    }

    public Restriction showCreateRestrictionForm(Sector sector) {
        return new RestrictionForm(formUtils).show(sector.getId(), null);
    }

    public void listSectors(List<Sector> sectors) {
        if (sectors.isEmpty()) {
            formUtils.showMessage("No se han encontrado sectores.");
            return;
        }

        var table = new ConsoleTable(terminal);

        var headers = new String[] {
                "ID",
                "Nombre",
                "Latitud",
                "Longitud",
                "Instrucciones de acceso",
                "Popularidad",
                "Tipo de terreno"
        };

        table.printTable(
                headers,
                sectors,
                Sector::getId,
                Sector::getName,
                Sector::getLatitude,
                Sector::getLongitude,
                Sector::getAccessInstructions,
                Sector::getPopularity,
                Sector::getTerrainType);
    }

    public void showDeletionImpact(List<Route> routes) {
        var writer = terminal.writer();
        formUtils.showMessage("[!] ATENCIÓN: Se van a eliminar los siguientes elementos asociados:");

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
        var msg = "¿Estás seguro de querer eliminar este sector" + (hasDependencies ? " y TODAS sus vías?" : "?");
        return askDeleteConfirmation(msg);
    }

    public boolean askDeleteRestrictionConfirmation() {
        return askDeleteConfirmation("¿Estás seguro de querer eliminar esta restricción?");
    }
}
