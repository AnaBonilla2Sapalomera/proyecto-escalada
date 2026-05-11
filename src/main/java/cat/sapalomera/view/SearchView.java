package cat.sapalomera.view;

import cat.sapalomera.model.entity.RouteDifficultyRangeResult;
import cat.sapalomera.model.entity.SchoolRestrictionResult;
import cat.sapalomera.model.enums.RouteStatus;
import cat.sapalomera.util.ConsoleTable;
import cat.sapalomera.util.RouteDifficultyInputValidator;
import cat.sapalomera.util.RouteUtils;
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
                new MenuItem("search_routes_by_difficulty", "Buscar vías por rango de dificultad"),
                new MenuItem("search_routes_by_status", "Buscar vías por estado"),
                new MenuItem("search_schools_with_restrictions", "Buscar escuelas con restricciones activas"),
                new MenuItem("search_sectors_by_min_routes", "Buscar sectores por mínimo de vías disponibles"),
                new MenuItem("search_recently_suitable", "Vías que han pasado a apta recientemente"),
                new MenuItem("back", "Volver")));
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

    public int askMinDifficulty() {
        return askDifficulty("Dificultad mínima (ej. 6a): ");
    }

    public int askMaxDifficulty() {
        return askDifficulty("Dificultad máxima (ej. 7b+): ");
    }

    private int askDifficulty(String message) {
        var difficultyValidator = new RouteDifficultyInputValidator(false);
        var difficulty = formUtils.askWithValidator(difficultyValidator, message);
        return RouteUtils.difficultyNumericValue(difficulty);
    }

    public void showInvalidMinMaxDifficulty() {
        formUtils.showMessage("La dificultad mínima no puede superar a la máxima.");
    }

    public void listRouteSearchResults(List<RouteDifficultyRangeResult> results) {
        if (results.isEmpty()) {
            formUtils.showMessage("No se encontraron vías en este rango de dificultad.");
            return;
        }

        var table = new ConsoleTable(terminal);
        var headers = new String[] { "Vía", "Dificultad", "Sector", "Escuela" };

        table.printTable(
                headers,
                results,
                RouteDifficultyRangeResult::getRouteName,
                RouteDifficultyRangeResult::getDifficulty,
                RouteDifficultyRangeResult::getSectorName,
                RouteDifficultyRangeResult::getSchoolName);
    }

    public void listSchoolRestrictions(List<SchoolRestrictionResult> results) {
        if (results.isEmpty()) {
            formUtils.showMessage("No se han encontrado escuelas con restricciones activas.");
            return;
        }

        var table = new ConsoleTable(terminal);

        var headers = new String[] {
                "Escuela",
                "Restricción",
                "Inicio",
                "Fin"
        };

        table.printTable(
                headers,
                results,
                SchoolRestrictionResult::getSchoolName,
                SchoolRestrictionResult::getRestrictionDescription,
                SchoolRestrictionResult::getStartDate,
                SchoolRestrictionResult::getEndDate);
    }

    public int askMinRoutes() {
        return formUtils.askInteger("Número mínimo de vías: ", 0);
    }
}
