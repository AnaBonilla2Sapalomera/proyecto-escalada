package cat.sapalomera.escalada.persistence.dao;

import cat.sapalomera.escalada.model.entity.Restriction;

import java.util.List;

public interface RestrictionDAO extends DAO<Restriction, Long> {
    List<Restriction> findAllBySector(Long sectorId);

    List<Restriction> findAllByRoute(Long routeId);
}
