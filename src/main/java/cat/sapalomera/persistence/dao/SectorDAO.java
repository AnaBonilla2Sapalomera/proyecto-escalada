package cat.sapalomera.persistence.dao;

import cat.sapalomera.model.entity.Sector;

import java.util.List;

public interface SectorDAO extends DAO<Sector, Long> {
    List<Sector> search(String query);

    List<Sector> findAllBySchool(Long schoolId);

    List<Sector> findWithMinAvailableRoutes(int minRoutes);
}
