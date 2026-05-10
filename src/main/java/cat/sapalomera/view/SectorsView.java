package cat.sapalomera.view;

import cat.sapalomera.model.entity.School;
import cat.sapalomera.model.entity.Sector;
import cat.sapalomera.util.ConsoleTable;
import cat.sapalomera.view.form.SectorForm;
import org.jline.terminal.Terminal;

import java.util.List;
import java.util.Optional;

public class SectorsView extends AbstractView {

    public SectorsView(Terminal terminal) {
        super(terminal);
    }

    public String showSubMenu(School school) {
        return showMenu("Sectores de " + school.getName() + ". Selecciona una opción:", List.of(
                new MenuItem("create", "Crear"),
                new MenuItem("select", "Seleccionar sector"),
                new MenuItem("list", "Listar"),
                new MenuItem("back", "Volver")
        ));
    }

    public String showSectorSubMenu(Sector sector) {
        return showMenu("Opciones para " + sector.getName() + ":", List.of(
                new MenuItem("manage_routes", "Gestionar Vías"),
                new MenuItem("modify", "Modificar"),
                new MenuItem("delete", "Eliminar"),
                new MenuItem("back", "Volver")
        ));
    }

    public Optional<Sector> selectSector(List<Sector> sectors) {
        return selectEntityFromList(
                sectors,
                "Selecciona un sector:",
                "Ningún sector para seleccionar.",
                Sector::getName,
                Sector::getId
        );
    }

    public Sector showCreateSectorForm(long schoolId) {
        return new SectorForm(formUtils).create(schoolId);
    }

    public Sector showModifySectorForm(long schoolId, Sector sector) {
        return new SectorForm(formUtils).modify(schoolId, sector);
    }

    public void listSectors(List<Sector> sectors) {
        if (sectors.isEmpty()) {
            terminal.writer().println("No hay sectores registrados.");
            terminal.flush();
            return;
        }

        var table = new ConsoleTable(terminal);

        var headers = new String[]{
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
                Sector::getTerrainType
        );
    }

    public boolean askDeleteConfirmation() {
        return askDeleteConfirmation("Estás seguro de querer eliminar este sector?");
    }
}
