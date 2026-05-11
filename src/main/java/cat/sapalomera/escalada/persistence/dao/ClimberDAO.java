package cat.sapalomera.escalada.persistence.dao;

import cat.sapalomera.escalada.model.entity.Climber;

import java.util.List;

public interface ClimberDAO extends DAO<Climber, Long> {
    List<Climber> search(String query);

    List<Climber> findClimbersByMaxDifficulty(int difficultyValue);
}
