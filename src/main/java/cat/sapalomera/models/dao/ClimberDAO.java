package cat.sapalomera.models.dao;

import cat.sapalomera.models.Climber;

import java.util.List;
import java.util.Optional;

public class ClimberDAO implements DAO<Climber, Long>{
    @Override
    public void save(Climber obj) {

    }

    @Override
    public void update(Climber obj) {

    }

    @Override
    public void delete(Climber obj) {

    }

    @Override
    public Optional<Climber> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public List<Climber> findAll() {
        return List.of();
    }
}
