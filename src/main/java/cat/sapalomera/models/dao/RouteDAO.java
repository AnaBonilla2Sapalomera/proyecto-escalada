package cat.sapalomera.models.dao;

import cat.sapalomera.models.Route;

import java.util.List;
import java.util.Optional;

public class RouteDAO implements DAO<Route, Long> {

    @Override
    public void save(Route obj) {

    }

    @Override
    public void update(Route obj) {

    }

    @Override
    public void delete(Route obj) {

    }

    @Override
    public Optional<Route> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public List<Route> findAll() {
        return List.of();
    }
}
