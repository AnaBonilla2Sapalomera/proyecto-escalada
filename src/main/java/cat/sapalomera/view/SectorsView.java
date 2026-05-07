package cat.sapalomera.view;

import cat.sapalomera.model.entity.School;
import cat.sapalomera.model.enums.Popularity;
import cat.sapalomera.model.entity.Sector;
import cat.sapalomera.model.enums.TerrainType;
import cat.sapalomera.util.FormUtils;
import cat.sapalomera.util.ConsoleTable;
import org.jline.prompt.PrompterFactory;
import org.jline.reader.LineReaderBuilder;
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
        var reader = LineReaderBuilder.builder().terminal(terminal).build();

        var name = FormUtils.askStringRequired(reader, "Nombre del sector: ");

        var latitude = FormUtils.askDouble(reader, "Latitud del sector: ");
        var longitude = FormUtils.askDouble(reader, "Longitud del sector: ");

        var accessInstructions = FormUtils.askStringRequired(reader, "Instrucciones de acceso: ");

        var rankPopularity = List.of(Popularity.HIGH, Popularity.MEDIUM, Popularity.LOW);
        var popularity = FormUtils.askListOptions(terminal, "Popularidad: ", rankPopularity);

        var terrainTypes = List.of(TerrainType.ROCK, TerrainType.ICE);
        var terrainType = FormUtils.askListOptions(terminal, "Tipo de terreno: ", terrainTypes);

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
}
