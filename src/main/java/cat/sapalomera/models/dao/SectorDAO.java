package cat.sapalomera.models.dao;

import cat.sapalomera.models.School;
import cat.sapalomera.models.Sector;

import java.util.List;

public interface SectorDAO extends DAO<Sector, Long> {
    List<Sector> search(String query);

    List<Sector> findAllBySchool(School school);
}
