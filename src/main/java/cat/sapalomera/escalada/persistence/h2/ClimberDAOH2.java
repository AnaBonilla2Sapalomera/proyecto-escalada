package cat.sapalomera.escalada.persistence.h2;

import cat.sapalomera.escalada.model.entity.Climber;
import cat.sapalomera.escalada.persistence.dao.ClimberDAO;
import org.jdbi.v3.core.Jdbi;

import java.util.List;
import java.util.Optional;

public class ClimberDAOH2 implements ClimberDAO {
    private final Jdbi jdbi;

    public ClimberDAOH2(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    @Override
    public Long save(Climber climber) {
        return jdbi.withHandle(handle -> handle.createUpdate("""
                    insert into CLIMBERS (
                        FULL_NAME,
                        NICKNAME,
                        BIRTH_DATE,
                        PREFERRED_STYLE
                    )
                    values (
                        :fullName,
                        :nickname,
                        :birthDate,
                        :preferredStyle
                    )
                """)
                .bindBean(climber)
                .executeAndReturnGeneratedKeys()
                .mapTo(Long.class)
                .one());
    }

    @Override
    public void update(Climber climber) {
        jdbi.useHandle(handle -> handle.createUpdate("""
                    update CLIMBERS
                    set
                        FULL_NAME = :fullName,
                        NICKNAME = :nickname,
                        BIRTH_DATE = :birthDate,
                        PREFERRED_STYLE = :preferredStyle,
                        MAX_ROUTE_ID = :maxRouteId
                    where ID = :id
                """)
                .bindBean(climber)
                .execute());
    }

    @Override
    public void delete(Climber climber) {
        jdbi.useHandle(handle -> handle.createUpdate("""
                    delete from CLIMBERS
                    where ID = :id
                """)
                .bind("id", climber.getId())
                .execute());
    }

    @Override
    public Optional<Climber> findById(Long id) {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select *
                    from CLIMBERS
                    where ID = :id
                """)
                .bind("id", id)
                .mapToBean(Climber.class)
                .findOne());
    }

    @Override
    public List<Climber> findAll() {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select *
                    from CLIMBERS
                """)
                .mapToBean(Climber.class)
                .list());
    }

    @Override
    public List<Climber> search(String query) {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select *
                    from CLIMBERS
                    where FULL_NAME LIKE :query
                       or NICKNAME LIKE :query
                """)
                .bind("query", "%" + query + "%")
                .mapToBean(Climber.class)
                .list());
    }

    @Override
    public List<Climber> findClimbersByMaxDifficulty(int difficultyValue) {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select c.*
                    from CLIMBERS c
                    join ROUTES r on c.MAX_ROUTE_ID = r.ID
                    where r.DIFFICULTY_VALUE = :difficultyValue
                """)
                .bind("difficultyValue", difficultyValue)
                .mapToBean(Climber.class)
                .list());
    }
}
