package cat.sapalomera.persistence.dao;

import cat.sapalomera.model.entity.Restriction;

import java.util.List;

public interface RestrictionDAO extends DAO<Restriction, Long> {
    List<Restriction> findAllBySector(Long sectorId);

    List<Restriction> findAllByRoute(Long routeId);
}
