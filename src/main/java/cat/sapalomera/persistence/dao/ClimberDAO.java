package cat.sapalomera.persistence.dao;

import cat.sapalomera.model.entity.Climber;

import java.util.List;

public interface ClimberDAO extends DAO<Climber, Long> {
    List<Climber> search(String query);

    List<Climber> findClimbersByMaxDifficulty(int difficultyValue);
}
