package cat.sapalomera.persistence.dao;

import cat.sapalomera.model.entity.Route;
import cat.sapalomera.model.entity.Sector;

import java.util.List;

public interface RouteDAO extends DAO<Route, Long> {
    List<Route> findAllBySector(Sector sector);

    List<Route> search(String query);
}
