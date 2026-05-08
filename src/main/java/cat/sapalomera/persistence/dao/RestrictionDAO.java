package cat.sapalomera.persistence.dao;

import cat.sapalomera.model.entity.Restriction;
import cat.sapalomera.model.entity.Route;
import cat.sapalomera.model.entity.Sector;

import java.util.List;

public interface RestrictionDAO extends DAO<Restriction, Long> {
    List<Restriction> findAllBySector(Sector sector);
    List<Restriction> findAllByRoute(Route route);
}
