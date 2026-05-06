package cat.sapalomera.models.dao;

import cat.sapalomera.models.Route;

import java.util.List;

public interface RouteDAO extends DAO<Route, Long> {
    List<Route> search(String query);
}
