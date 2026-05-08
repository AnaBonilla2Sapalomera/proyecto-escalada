package cat.sapalomera.view;

import cat.sapalomera.model.enums.RouteStatus;
import cat.sapalomera.util.FormUtils;
import org.jline.prompt.PrompterFactory;
import org.jline.reader.UserInterruptException;
import org.jline.terminal.Terminal;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class SearchView {
    private final Terminal terminal;

    public SearchView(Terminal terminal) {
        this.terminal = terminal;
    }

    public String showSearchMenu() {
        var prompter = PrompterFactory.create(terminal);
        var builder = prompter.newBuilder();

        builder.createListPrompt()
                .name("option").message("¿Qué deseas buscar?")
                .newItem("search_climbers").text("Buscar Escaladores").add()
                .newItem("search_schools").text("Buscar Escuelas").add()
                .newItem("search_sectors").text("Buscar Sectores").add()
                .newItem("search_routes").text("Buscar Vías").add()
                .newItem("search_routes_by_status").text("Buscar Vías según estado").add()
                .newItem("back").text("Volver").add()
                .addPrompt();

        try {
            var result = prompter.prompt(Collections.emptyList(), builder.build());
            return result.get("option").getDisplayResult();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Optional<String> getSearchQuery(String message) {
        try {
            var formUtils = new FormUtils(terminal);
            var result = formUtils.askString(message);
            return Optional.of(result);

        } catch (UserInterruptException e) {
            return Optional.empty();
        }
    }

    public RouteStatus askRouteStatus() {
        var formUtils = new FormUtils(terminal);
        var statuses = List.of(RouteStatus.values());
        return formUtils.askListOptions("Estado de la via:", statuses);
    }
}
