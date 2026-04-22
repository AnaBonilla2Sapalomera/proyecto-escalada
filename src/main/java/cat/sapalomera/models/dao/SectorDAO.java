package cat.sapalomera.models.dao;

import cat.sapalomera.models.Sector;
import org.jdbi.v3.core.Jdbi;

import java.util.List;
import java.util.Optional;

public class SectorDAO implements DAO<Sector, Long>{
    private final Jdbi jdbi;

    public SectorDAO(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    @Override
    public void save(Sector sector) {

    }

    @Override
    public void update(Sector sector) {

    }

    @Override
    public void delete(Sector sector) {

    }

    @Override
    public Optional<Sector> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public List<Sector> findAll() {
        return List.of();
    }
}
