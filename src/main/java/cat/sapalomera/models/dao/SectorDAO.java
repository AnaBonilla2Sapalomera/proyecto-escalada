package cat.sapalomera.models.dao;

import cat.sapalomera.models.Sector;

import java.util.List;

public interface SectorDAO extends DAO<Sector, Long> {

    List<Sector> findAllById(Long id);

}
