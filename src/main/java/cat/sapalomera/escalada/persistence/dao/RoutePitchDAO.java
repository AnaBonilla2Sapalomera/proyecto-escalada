package cat.sapalomera.escalada.persistence.dao;

import cat.sapalomera.escalada.model.entity.RoutePitch;

import java.util.List;

public interface RoutePitchDAO extends DAO<RoutePitch, Long> {
    List<RoutePitch> findAllByRoute(long routeId);
}
