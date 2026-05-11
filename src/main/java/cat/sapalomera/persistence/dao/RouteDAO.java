package cat.sapalomera.persistence.dao;

import cat.sapalomera.model.entity.Route;
import cat.sapalomera.model.entity.RouteDifficultyRangeResult;
import cat.sapalomera.model.entity.RouteLengthResult;
import cat.sapalomera.model.enums.RouteStatus;

import java.time.LocalDate;
import java.util.List;

public interface RouteDAO extends DAO<Route, Long> {
    List<Route> search(String query);

    List<Route> findAllByStatus(RouteStatus status);

    List<Route> findAllBySector(Long sectorId);

    List<Route> findAllByCreator(Long climberId);

    List<RouteDifficultyRangeResult> findByDifficultyRange(int minDifficulty, int maxDifficulty);

    List<RouteLengthResult> findLongestOfSchool(Long schoolId);

    List<Route> findRecentlySuitable(LocalDate since);

    List<Route> findAllFutureRoutes();
}
