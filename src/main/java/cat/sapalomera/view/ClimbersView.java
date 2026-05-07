package cat.sapalomera.view;

import cat.sapalomera.model.entity.Climber;
import cat.sapalomera.model.entity.Route;
import cat.sapalomera.model.enums.RouteType;
import cat.sapalomera.util.ConsoleTable;
import cat.sapalomera.util.FormUtils;
import org.jline.prompt.PrompterFactory;
import org.jline.reader.LineReaderBuilder;
import org.jline.terminal.Terminal;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class ClimbersView {
    private final Terminal terminal;

    public ClimbersView(Terminal terminal) {
        this.terminal = terminal;
    }

    public String showSubMenu() {
        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        builder.createListPrompt()
                .name("option").message("Selecciona una opción:")
                .newItem("create").text("Crear").add()
                .newItem("select").text("Seleccionar escalador").add()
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

    public String showClimberSubMenu(Climber climber) {
        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        builder.createListPrompt()
                .name("option").message("Opciones para " + climber.getNickname() + ":")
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

    public Climber showCreateClimberForm() {
        var reader = LineReaderBuilder.builder().terminal(terminal).build();

        var fullName = FormUtils.askStringRequired(reader, "Nombre completo: ");
        var nickname = FormUtils.askStringRequired(reader, "Nombre de usuario: ");
        var birthDate = FormUtils.askDate(reader, "Fecha de nacimiento (YYYY-MM-DD): ");

        var routeTypes = List.of(RouteType.SPORT, RouteType.TRAD, RouteType.ICE);
        var preferredStyle = FormUtils.askListOptions(terminal, "Estilo favorito: ", routeTypes);

        return new Climber(0, fullName, nickname, birthDate, preferredStyle);
    }

    public void listClimbers(List<Climber> climbers) {
        if (climbers.isEmpty()) {
            terminal.writer().println("No hay escaladores registrados.");
            terminal.flush();
            return;
        }

        var table = new ConsoleTable(terminal);

        var headers = new String[]{
                "ID",
                "Nombre completo",
                "Nombre de usuario",
                "Fecha de nacimiento",
                "Estilo favorito",
        };

        table.printTable(
                headers,
                climbers,
                Climber::getId,
                Climber::getFullName,
                Climber::getNickname,
                Climber::getBirthDate,
                Climber::getPreferredStyle
        );
    }


    public Optional<Climber> selectClimber(List<Climber> climbers) {
        if (climbers.isEmpty()) {
            terminal.writer().println("Ninguna escuela para seleccionar.");
            terminal.flush();
            return Optional.empty();
        }

        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        var listPrompt = builder.createListPrompt()
                .name("climber").message("Selecciona un escalador:");

        for (var climber : climbers) {
            listPrompt.newItem(String.valueOf(climber.getId())).text(climber.getNickname()).add();
        }
        listPrompt.addPrompt();

        try {
            var result = prompter.prompt(Collections.emptyList(), builder.build());
            var id = Long.parseLong(result.get("climber").getDisplayResult());
            return climbers.stream().filter(s -> s.getId() == id).findFirst();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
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
        return FormUtils.askYesNo(terminal, msg);
    }
}
