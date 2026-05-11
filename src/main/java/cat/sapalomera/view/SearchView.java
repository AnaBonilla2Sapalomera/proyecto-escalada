package cat.sapalomera.view;

import cat.sapalomera.model.enums.RouteStatus;
import org.jline.reader.UserInterruptException;
import org.jline.terminal.Terminal;

import java.util.List;
import java.util.Optional;

public class SearchView extends AbstractView {

    public SearchView(Terminal terminal) {
        super(terminal);
    }

    public String showSearchMenu() {
        return showMenu("¿Qué deseas buscar?", List.of(
                new MenuItem("search_climbers", "Buscar escaladores"),
                new MenuItem("search_schools", "Buscar escuelas"),
                new MenuItem("search_sectors", "Buscar sectores"),
                new MenuItem("search_routes", "Buscar vías"),
                new MenuItem("search_routes_by_status", "Buscar vías por estado"),
                new MenuItem("search_sectors_by_min_routes", "Buscar sectores por mínimo de vías disponibles"),
                new MenuItem("back", "Volver")
        ));
    }

    public Optional<String> getSearchQuery(String message) {
        try {
            var result = formUtils.askString(message);
            return Optional.of(result);

        } catch (UserInterruptException e) {
            return Optional.empty();
        }
    }

    public RouteStatus askRouteStatus() {
        var statuses = List.of(RouteStatus.values());
        return formUtils.askListOptions("Estado de la via:", statuses);
    }

    public int askMinRoutes() {
        return formUtils.askInteger("Número mínimo de vías: ", 0);
    }
}
