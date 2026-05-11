package cat.sapalomera.persistence.dao;

import cat.sapalomera.model.entity.RoutePitch;

import java.util.List;

public interface RoutePitchDAO extends DAO<RoutePitch, Long> {
    List<RoutePitch> findAllByRoute(long routeId);
}
