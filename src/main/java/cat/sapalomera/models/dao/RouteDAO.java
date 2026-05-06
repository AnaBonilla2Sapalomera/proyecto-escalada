package cat.sapalomera.models.dao;

import cat.sapalomera.models.Route;
import cat.sapalomera.models.Sector;

import java.util.List;

public interface RouteDAO extends DAO<Route, Long> {
    List<Route> findAllBySector(Sector sector);

    List<Route> search(String query);
}
