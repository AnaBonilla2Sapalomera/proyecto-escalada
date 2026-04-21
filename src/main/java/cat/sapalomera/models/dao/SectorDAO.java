package cat.sapalomera.models.dao;

import cat.sapalomera.models.Sector;

import java.util.List;
import java.util.Optional;

public class SectorDAO implements DAO<Sector, Long>{
    @Override
    public void save(Sector obj) {

    }

    @Override
    public void update(Sector obj) {

    }

    @Override
    public void delete(Sector obj) {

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
