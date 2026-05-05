package cat.sapalomera.models.dao;

import cat.sapalomera.models.Climber;

import java.util.List;

public interface ClimberDAO extends DAO<Climber, Long> {
    List<Climber> search(String query);
}
