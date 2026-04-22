package cat.sapalomera.models.dao;

import cat.sapalomera.models.Route;
import org.jdbi.v3.core.Jdbi;

import java.util.List;
import java.util.Optional;

public class RouteDAO implements DAO<Route, Long> {
    private final Jdbi jdbi;

    public RouteDAO(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    @Override
    public void save(Route route) {

    }

    @Override
    public void update(Route route) {

    }

    @Override
    public void delete(Route route) {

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
