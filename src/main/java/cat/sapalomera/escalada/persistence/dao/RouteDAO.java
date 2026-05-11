package cat.sapalomera.escalada.persistence.dao;

import cat.sapalomera.escalada.model.entity.Route;
import cat.sapalomera.escalada.model.entity.RouteLengthResult;
import cat.sapalomera.escalada.model.enums.RouteStatus;

import java.time.LocalDate;
import java.util.List;

public interface RouteDAO extends DAO<Route, Long> {
    List<Route> search(String query);

    List<Route> findAllByStatus(RouteStatus status);

    List<Route> findAllBySector(Long sectorId);

    List<Route> findAllByCreator(Long climberId);

    List<Route> findByDifficultyRange(int minDifficulty, int maxDifficulty);

    List<RouteLengthResult> findLongestOfSchool(Long schoolId);

    List<Route> findRecentlySuitable(LocalDate since);

    List<Route> findAllFutureRoutes();
}
