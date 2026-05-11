package cat.sapalomera.persistence.dao;

import cat.sapalomera.model.entity.Climber;
import cat.sapalomera.model.entity.Route;
import cat.sapalomera.model.entity.Sector;
import cat.sapalomera.model.enums.RouteStatus;

import java.util.List;

public interface RouteDAO extends DAO<Route, Long> {
    List<Route> search(String query);

    List<Route> findAllByStatus(RouteStatus status);

    List<Route> findAllBySector(Sector sector);

    List<Route> findAllByCreator(Climber climber);

    List<Route> findAllFutureRoutes();
}
