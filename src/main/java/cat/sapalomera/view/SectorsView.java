package cat.sapalomera.view;

import cat.sapalomera.model.entity.School;
import cat.sapalomera.model.enums.Popularity;
import cat.sapalomera.model.entity.Sector;
import cat.sapalomera.model.enums.TerrainType;
import cat.sapalomera.util.FormUtils;
import cat.sapalomera.util.ConsoleTable;
import org.jline.prompt.PrompterFactory;
import org.jline.terminal.Terminal;

import java.util.*;

public class SectorsView {
    private final Terminal terminal;

    public SectorsView(Terminal terminal) {
        this.terminal = terminal;
    }

    /**
     * function to show the submenu of sectors
     *
     * @param school the parent school
     * @return returns the option selected by the user
     */
    public String showSubMenu(School school) {
        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        builder.createListPrompt()
                .name("option").message("Sectores de " + school.getName() + ". Selecciona una opción:")
                .newItem("create").text("Crear").add()
                .newItem("select").text("Seleccionar sector").add()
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

    public String showSectorSubMenu(Sector sector) {
        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        builder.createListPrompt()
                .name("option").message("Opciones para " + sector.getName() + ":")
                .newItem("manage_routes").text("Gestionar Vías").add()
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

    /**
     * function to select a sector from a list of sectors
     *
     * @param sectors the list of sectors to select from
     * @return returns the selected sector
     */
    public Optional<Sector> selectSector(List<Sector> sectors) {
        if (sectors.isEmpty()) {
            terminal.writer().println("Ningún sector para seleccionar.");
            terminal.flush();
            return Optional.empty();
        }

        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        var listPrompt = builder.createListPrompt()
                .name("sector").message("Selecciona un sector:");

        for (var sector : sectors) {
            listPrompt.newItem(String.valueOf(sector.getId())).text(sector.getName()).add();
        }

        listPrompt.addPrompt();

        try {
            var result = prompter.prompt(Collections.emptyList(), builder.build());
            var id = Long.parseLong(result.get("sector").getDisplayResult());
            return sectors.stream().filter(s -> s.getId() == id).findFirst();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * function to show the form to create a new sector
     *
     * @param schoolId the id of the school where the sector will be created
     * @return returns a new sector object with the data from the form
     */
    public Sector showCreateSectorForm(long schoolId) {
        var formUtils = new FormUtils(terminal);

        var name = formUtils.askStringRequired("Nombre del sector: ");

        var latitude = formUtils.askDouble("Latitud del sector: ");
        var longitude = formUtils.askDouble("Longitud del sector: ");

        var accessInstructions = formUtils.askStringRequired("Instrucciones de acceso: ");

        var rankPopularity = List.of(Popularity.HIGH, Popularity.MEDIUM, Popularity.LOW);
        var popularity = formUtils.askListOptions("Popularidad: ", rankPopularity);

        var terrainTypes = List.of(TerrainType.ROCK, TerrainType.ICE);
        var terrainType = formUtils.askListOptions("Tipo de terreno: ", terrainTypes);

        return new Sector(0, name, latitude, longitude, accessInstructions, popularity, terrainType, schoolId);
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
        var formUtils = new FormUtils(terminal);
        var msg = "Estás seguro de querer eliminar este sector?";
        return formUtils.askYesNo(msg);
    }

    public void showFormCancelledMessage() {
        var formUtils = new FormUtils(terminal);
        formUtils.showMessage("Formulario cancelado.");
    }
}
